import { useState } from "react";
import "./App.css";

function App() {
  const [interest, setInterest] = useState("Gaming");
  const [audience, setAudience] = useState("India");
  const [language, setLanguage] = useState("English");
  const [results, setResults] = useState(false);
  const [recommendations, setRecommendations] = useState([]);
  const niches = {
    Gaming: [
      ["Gaming Tutorials", "Tutorials, tips and beginner guides"],
      ["Gaming News", "Updates, esports and gaming announcements"],
      ["Mobile Gaming", "Mobile game reviews and strategies"]
    ],
    Technology: [
      ["AI Tools", "AI tutorials and productivity tools"],
      ["Tech Reviews", "Gadgets, comparisons and reviews"],
      ["Software Tutorials", "Practical software learning guides"]
    ],
    Education: [
      ["Study Techniques", "Learning methods and exam preparation"],
      ["Career Guidance", "Skills, jobs and career advice"],
      ["Science Explained", "Simple explanations of science"]
    ],
    Finance: [
      ["Personal Finance", "Saving, budgeting and money basics"],
      ["Financial Education", "Explaining financial concepts"],
      ["Business Stories", "Companies and business case studies"]
    ],
    Entertainment: [
      ["Animated Stories", "Original stories and animation"],
      ["Movie Analysis", "Film reviews and storytelling"],
      ["Interesting Facts", "Educational facts and discoveries"]
    ]
  };

  async function findNiches() {
  try {
    const response = await fetch(
      "http://localhost:8080/api/niches/search",
      {
        method: "POST",
        headers: {
          "Content-Type": "application/json"
        },
        body: JSON.stringify({
          category: interest,
          audience: audience,
          language: language,
          contentType: "Both"
        })
      }
    );

    if (!response.ok) {
      throw new Error("API request failed");
    }

    const data = await response.json();
    setRecommendations(data);
    console.log(data);
    setResults(true);

  } catch (error) {
    console.error(error);
  }
}

  return (
    <div className="app">
      <nav className="navbar">
        <div className="logo">
          <span className="logo-icon">N</span>
          NichePilot
        </div>

        <div className="nav-links">
          <a href="#discover">Discover</a>
          <a href="#features">Features</a>
          <a href="#about">About</a>
        </div>

        <button className="nav-button"
          onClick={() => document.getElementById("discover").scrollIntoView({ behavior: "smooth" })}>
          Get Started
        </button>
      </nav>

      <main>
        <section className="hero">
          <div className="hero-tag">
            ✦ YOUR YOUTUBE GROWTH STARTS HERE
          </div>

          <h1>
            Find Your Next
            <span> YouTube Niche.</span>
          </h1>

          <p className="hero-description">
            Discover content opportunities, explore your interests
            and find your next big YouTube idea with NichePilot.
          </p>

          <a className="hero-link" href="#discover">
            Explore niches <span>→</span>
          </a>
        </section>

        <section className="search-section" id="discover">
          <div className="section-heading">
            <span className="eyebrow">NICHE DISCOVERY</span>
            <h2>What do you want to create?</h2>
            <p>Tell us about your channel preferences.</p>
          </div>

          <div className="search-card">
            <div className="form-group">
              <label>Your interest</label>
              <select value={interest}
                onChange={(e) => {
                  setInterest(e.target.value);
                  setResults(false);
                }}>
                <option>Gaming</option>
                <option>Technology</option>
                <option>Education</option>
                <option>Finance</option>
                <option>Entertainment</option>
              </select>
            </div>

            <div className="form-group">
              <label>Target audience</label>
              <select value={audience}
                onChange={(e) => setAudience(e.target.value)}>
                <option>India</option>
                <option>USA</option>
                <option>Global</option>
              </select>
            </div>

            <div className="form-group">
              <label>Content language</label>
              <select value={language}
                onChange={(e) => setLanguage(e.target.value)}>
                <option>English</option>
                <option>Hindi</option>
                <option>Kannada</option>
                <option>Tamil</option>
                <option>Telugu</option>
              </select>
            </div>

            <button className="search-button" onClick={findNiches}>
              Find Niches <span>→</span>
            </button>
          </div>

          {results && (
            <div className="results">
              <h2>Explore {interest} niches</h2>
              <p>
                Suggestions for {audience} · {language}
              </p>

              <div className="niche-grid">
                {recommendations.map((niche, index) => (
                  <div className="niche-card" key={niche.nicheName}>
                    <span className="niche-number">
                      0{index + 1}
                    </span>
                    <h3>{niche.nicheName}</h3>
                    <p>{niche.description}</p>
                    <span className="explore-text">
                      Explore idea →
                    </span>
                  </div>
                ))}
              </div>
              <small>
                Demo recommendations only. Live YouTube research
                will be integrated in a later development phase.
              </small>
            </div>
          )}
        </section>

        <section className="features" id="features">
          <div className="section-heading">
            <span className="eyebrow">WHY NICHEPILOT?</span>
            <h2>Everything starts with an idea.</h2>
            <p>Research your next channel opportunity.</p>
          </div>

          <div className="feature-grid">
            <div className="feature-card">
              <span>⌕</span>
              <h3>Niche Discovery</h3>
              <p>Explore content categories that match your interests.</p>
            </div>

            <div className="feature-card">
              <span>↗</span>
              <h3>Competition Analysis</h3>
              <p>Understand the competitive landscape of a niche.</p>
            </div>

            <div className="feature-card">
              <span>◎</span>
              <h3>Trend Research</h3>
              <p>Explore topics and understand content trends.</p>
            </div>

            <div className="feature-card">
              <span>✧</span>
              <h3>Video Ideas</h3>
              <p>Discover new directions for your content strategy.</p>
            </div>
          </div>
        </section>
      </main>

      <footer id="about">
        <div className="logo">
          <span className="logo-icon">N</span>
          NichePilot
        </div>
        <p>Discover smarter. Create better.</p>
        <small>© 2026 NichePilot. Built for creators.</small>
      </footer>
    </div>
  );
}

export default App;