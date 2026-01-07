import { useEffect, useMemo, useState } from 'react';
import { fetchInteractionDetail, fetchInteractions } from './api.js';

const CHANNEL_LABELS = {
  EMAIL: 'Email',
  SMS: 'SMS',
  WHATSAPP: 'WhatsApp',
  VIDEO: 'Video'
};

export default function App() {
  const [interactions, setInteractions] = useState([]);
  const [selectedId, setSelectedId] = useState(null);
  const [detail, setDetail] = useState(null);
  const [filter, setFilter] = useState('ALL');
  const [error, setError] = useState('');

  const summary = useMemo(() => {
    const totalEvents = interactions.reduce((sum, item) => sum + (item.eventCount || 0), 0);
    const lastEvent = interactions
      .filter((item) => item.lastEventAt)
      .sort((a, b) => new Date(b.lastEventAt) - new Date(a.lastEventAt))[0];
    return {
      total: interactions.length,
      totalEvents,
      lastEventAt: lastEvent ? lastEvent.lastEventAt : null
    };
  }, [interactions]);

  useEffect(() => {
    fetchInteractions()
      .then((data) => {
        setInteractions(data);
        if (data.length > 0) {
          setSelectedId(data[0].id);
        }
      })
      .catch((err) => setError(err.message));
  }, []);

  useEffect(() => {
    if (!selectedId) {
      return;
    }
    fetchInteractionDetail(selectedId)
      .then((data) => setDetail(data))
      .catch((err) => setError(err.message));
  }, [selectedId]);

  const filtered = useMemo(() => {
    if (filter === 'ALL') {
      return interactions;
    }
    return interactions.filter((item) => item.channel === filter);
  }, [interactions, filter]);

  return (
    <div className="app">
      <header className="app__header">
        <div>
          <h1>Interaction Dashboard</h1>
          <p>One platform for email, SMS, WhatsApp, and video/audio engagement data.</p>
        </div>
        <div className="app__filters">
          <label htmlFor="channel">Channel</label>
          <select id="channel" value={filter} onChange={(event) => setFilter(event.target.value)}>
            <option value="ALL">All</option>
            {Object.keys(CHANNEL_LABELS).map((key) => (
              <option key={key} value={key}>
                {CHANNEL_LABELS[key]}
              </option>
            ))}
          </select>
          <div className="app__platforms">
            {Object.values(CHANNEL_LABELS).map((label) => (
              <span key={label} className="pill">
                {label}
              </span>
            ))}
          </div>
        </div>
      </header>

      {error && <div className="app__error">{error}</div>}

      <section className="summary">
        <div className="card summary__card">
          <h3>Total interactions</h3>
          <strong>{summary.total}</strong>
          <span className="summary__hint">Across all channels</span>
        </div>
        <div className="card summary__card">
          <h3>Tracked events</h3>
          <strong>{summary.totalEvents}</strong>
          <span className="summary__hint">Opens + clicks</span>
        </div>
        <div className="card summary__card">
          <h3>Last activity</h3>
          <strong>{summary.lastEventAt ? new Date(summary.lastEventAt).toLocaleString() : '—'}</strong>
          <span className="summary__hint">Most recent engagement</span>
        </div>
      </section>

      <main className="app__content">
        <section className="card">
          <h2>Interactions</h2>
          {filtered.length === 0 ? (
            <p>No interactions yet.</p>
          ) : (
            <ul className="list">
              {filtered.map((item) => (
                <li
                  key={item.id}
                  className={`list__item ${selectedId === item.id ? 'list__item--active' : ''}`}
                  onClick={() => setSelectedId(item.id)}
                >
                  <div>
                    <div className="list__title">{item.subject || item.recipient}</div>
                    <div className="list__meta">
                      {CHANNEL_LABELS[item.channel]} • {new Date(item.createdAt).toLocaleString()}
                    </div>
                  </div>
                  <div className="list__badge">{item.eventCount} events</div>
                </li>
              ))}
            </ul>
          )}
        </section>

        <section className="card">
          <h2>Details</h2>
          {!detail ? (
            <p>Select an interaction to see the details.</p>
          ) : (
            <div className="detail">
              <div className="detail__row">
                <span>Recipient</span>
                <strong>{detail.recipient}</strong>
              </div>
              <div className="detail__row">
                <span>Channel</span>
                <strong>{CHANNEL_LABELS[detail.channel]}</strong>
              </div>
              {detail.subject && (
                <div className="detail__row">
                  <span>Subject</span>
                  <strong>{detail.subject}</strong>
                </div>
              )}
              {detail.body && (
                <div className="detail__block">
                  <h3>Message</h3>
                  <p>{detail.body}</p>
                </div>
              )}
              {detail.transcript && (
                <div className="detail__block">
                  <h3>Transcript</h3>
                  <p>{detail.transcript}</p>
                </div>
              )}
              {detail.summary && (
                <div className="detail__block">
                  <h3>Summary</h3>
                  <p>{detail.summary}</p>
                </div>
              )}
              {detail.mediaUrl && (
                <div className="detail__block">
                  <h3>Media</h3>
                  <a href={detail.mediaUrl} target="_blank" rel="noreferrer">
                    Open media asset
                  </a>
                </div>
              )}
              {detail.targetUrl && (
                <div className="detail__block">
                  <h3>Target Link</h3>
                  <a href={detail.targetUrl} target="_blank" rel="noreferrer">
                    {detail.targetUrl}
                  </a>
                </div>
              )}
              {detail.durationSeconds && (
                <div className="detail__row">
                  <span>Duration</span>
                  <strong>{detail.durationSeconds} seconds</strong>
                </div>
              )}
              {detail.metadataJson && (
                <div className="detail__block">
                  <h3>Metadata</h3>
                  <pre>{detail.metadataJson}</pre>
                </div>
              )}
              <div className="detail__block">
                <h3>Tracking Events</h3>
                {detail.events.length === 0 ? (
                  <p>No events captured.</p>
                ) : (
                  <ul className="events">
                    {detail.events.map((event) => (
                      <li key={event.id}>
                        {event.eventType} • {new Date(event.createdAt).toLocaleString()} •{' '}
                        {event.ipAddress}
                      </li>
                    ))}
                  </ul>
                )}
              </div>
            </div>
          )}
        </section>
      </main>
    </div>
  );
}
