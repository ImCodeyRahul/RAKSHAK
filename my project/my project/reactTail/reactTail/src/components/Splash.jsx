import React from "react";

export default function Splash({ onContinue, onDonation }) {
  return (
    <div className="relative min-h-screen flex items-center justify-center overflow-hidden bg-black">
      <video
        autoPlay
        loop
        muted
        playsInline
        preload="auto"
        className="absolute inset-0 w-full h-full object-cover z-0"
      >
        <source src="/videos/bg.mp4" type="video/mp4" />
        Your browser does not support the video tag.
      </video>

      <div className="absolute inset-0 bg-black/40 z-10" />

      <div className="absolute top-10 left-10 w-40 h-40 bg-pink-300/40 rounded-full blur-3xl animate-pulse z-20"></div>
      <div className="absolute bottom-10 right-10 w-56 h-56 bg-blue-300/40 rounded-full blur-3xl animate-pulse z-20"></div>

      <div className="relative z-30 bg-white/50 p-8 rounded-3xl shadow-2xl text-center w-11/12 max-w-lg backdrop-blur-md border border-white/30">
        <div className="flex items-center justify-center mb-6">
          <div className="w-20 h-20 bg-red-100 rounded-full flex items-center justify-center shadow-inner">
            <svg
              xmlns="http://www.w3.org/2000/svg"
              className="h-12 w-12 text-red-600 animate-bounce"
              viewBox="0 0 24 24"
              fill="none"
              stroke="currentColor"
            >
              <path
                strokeLinecap="round"
                strokeLinejoin="round"
                strokeWidth={1.5}
                d="M13 10V3L4 14h7v7l9-11h-7z"
              />
            </svg>
          </div>
        </div>
        <h1 className="text-4xl font-extrabold text-gray-800">RakSHak</h1>
        <p className="text-gray-600 mt-3 italic">"A Friend in Tough Times"</p>
        <div className="mt-6 grid grid-cols-3 gap-4 text-sm text-gray-700">
          <div className="flex flex-col items-center">
            ⚡ <span className="font-semibold">Fast</span>
          </div>
          <div className="flex flex-col items-center">
            🔒 <span className="font-semibold">Secure</span>
          </div>
          <div className="flex flex-col items-center">
            🤝 <span className="font-semibold">Support</span>
          </div>
        </div>

        <div className="mt-8 flex gap-4 justify-center">
          <button
            onClick={onContinue}
            className="px-6 py-3 bg-red-600/90 text-white rounded-xl shadow-lg hover:bg-red-700 hover:scale-105 transition-all"
          >
            🚀 Get Started
          </button>
          <button
            onClick={onDonation}
            className="px-6 py-3 bg-green-600/90 text-white rounded-xl shadow-lg hover:bg-green-700 hover:scale-105 transition-all"
          >
            💝 Donation
          </button>
        </div>
      </div>
    </div>
  );
}
