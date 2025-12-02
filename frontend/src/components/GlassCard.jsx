import styled from "styled-components";

const GlassCardWrapper = styled.div`
  .card {
    position: relative;
    width: 260px;
    height: 330px;
    border-radius: 16px;
    z-index: 10;
    overflow: hidden;
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: flex-start;
    padding-top: 18px;
    box-shadow: 20px 20px 60px #bebebe, -20px -20px 60px #ffffff;
  }

  .bg {
    position: absolute;
    inset: 8px;
    background: rgba(255, 255, 255, 0.92);
    backdrop-filter: blur(24px);
    border-radius: 12px;
    outline: 1.5px solid white;
    z-index: 2;
  }

  .blob {
    position: absolute;
    z-index: 1;
    top: 50%;
    left: 50%;
    width: 160px;
    height: 160px;
    border-radius: 50%;
    background-color: black;
    filter: blur(20px);
    opacity: 0.9;
    animation: blobMove 6s infinite ease;
  }

  @keyframes blobMove {
    0% {
      transform: translate(-80%, -80%);
    }
    25% {
      transform: translate(30%, -60%);
    }
    50% {
      transform: translate(40%, 30%);
    }
    75% {
      transform: translate(-50%, 30%);
    }
    100% {
      transform: translate(-80%, -80%);
    }
  }

  .content {
    position: relative;
    z-index: 3;
    text-align: center;
  }
`;

export default function GlassCard({ children }) {
  return (
    <GlassCardWrapper>
      <div className="card">
        <div className="bg" />
        <div className="blob" />
        <div className="content">{children}</div>
      </div>
    </GlassCardWrapper>
  );
}
