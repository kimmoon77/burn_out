import { useState } from "react";
import "./App.css";

function App() {
  const [mood, setMood] = useState(3);
  const [sleepHours, setSleepHours] = useState(7);
  const [workHours, setWorkHours] = useState(8);
  const [surveyScore, setSurveyScore] = useState(50);
  const [journalText, setJournalText] = useState("");
  const [result, setResult] = useState(null);
  const [loading, setLoading] = useState(false);

  const submit = async () => {
    setLoading(true);
    setResult(null);

    try {
      const res = await fetch(`${import.meta.env.VITE_API_BASE}/api/checkin`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ mood, sleepHours, workHours, surveyScore, journalText }),
      });

      if (!res.ok) {
        const txt = await res.text();
        throw new Error(`HTTP ${res.status}: ${txt}`);
      }

      const data = await res.json();
      setResult(data);
    } catch (e) {
      setResult({ error: String(e.message || e) });
    } finally {
      setLoading(false);
    }
  };

  return (
    <div style={{ maxWidth: 520, margin: "40px auto", padding: 16 }}>
      <h2>번아웃 체크인</h2>

      <label>기분(1~5): {mood}</label>
      <input type="range" min="1" max="5" value={mood} onChange={(e) => setMood(Number(e.target.value))} />

      <label>수면시간(0~24): {sleepHours}</label>
      <input type="number" min="0" max="24" value={sleepHours} onChange={(e) => setSleepHours(Number(e.target.value))} />

      <label>업무시간(0~24): {workHours}</label>
      <input type="number" min="0" max="24" value={workHours} onChange={(e) => setWorkHours(Number(e.target.value))} />

      <label>설문점수(0~100): {surveyScore}</label>
      <input type="number" min="0" max="100" value={surveyScore} onChange={(e) => setSurveyScore(Number(e.target.value))} />

      <label>한 줄 일기(선택)</label>
      <textarea value={journalText} onChange={(e) => setJournalText(e.target.value)} rows={3} />

      <button onClick={submit} disabled={loading} style={{ marginTop: 12 }}>
        {loading ? "분석 중..." : "제출"}
      </button>

      {result && (
        <pre style={{ marginTop: 16, background: "#111", color: "#0f0", padding: 12, borderRadius: 8 }}>
          {JSON.stringify(result, null, 2)}
        </pre>
      )}
    </div>
  );
}

export default App;