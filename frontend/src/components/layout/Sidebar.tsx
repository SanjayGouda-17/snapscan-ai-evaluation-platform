import Link from 'next/link';
import { Home, FileText, CheckSquare, BarChart, Settings } from 'lucide-react';

export function Sidebar() {
  return (
    <div className="hidden md:flex flex-col w-64 bg-indigo-950 text-indigo-100 min-h-screen shadow-xl z-10">
      <div className="p-6">
        <h2 className="text-2xl font-bold text-white tracking-tight flex items-center gap-2">
          <span className="bg-indigo-600 p-1.5 rounded-lg shadow-inner text-white">⚡</span> SNAPSCAN
        </h2>
        <p className="text-indigo-400 text-xs mt-1 uppercase tracking-wider font-semibold">Enterprise Grading</p>
      </div>
      
      <nav className="flex-1 px-4 space-y-2 mt-4">
        <Link href="/" className="flex items-center gap-3 px-3 py-2.5 rounded-md hover:bg-indigo-900 transition-colors group">
          <Home size={20} className="text-indigo-400 group-hover:text-white transition-colors" />
          <span className="font-medium">Dashboard</span>
        </Link>
        <Link href="/exams" className="flex items-center gap-3 px-3 py-2.5 rounded-md hover:bg-indigo-900 transition-colors group">
          <FileText size={20} className="text-indigo-400 group-hover:text-white transition-colors" />
          <span className="font-medium">Exams & Papers</span>
        </Link>
        <Link href="/evaluations" className="flex items-center gap-3 px-3 py-2.5 rounded-md hover:bg-indigo-900 transition-colors group">
          <CheckSquare size={20} className="text-indigo-400 group-hover:text-white transition-colors" />
          <span className="font-medium">Evaluations</span>
        </Link>
        <Link href="/analytics" className="flex items-center gap-3 px-3 py-2.5 rounded-md hover:bg-indigo-900 transition-colors group">
          <BarChart size={20} className="text-indigo-400 group-hover:text-white transition-colors" />
          <span className="font-medium">Analytics</span>
        </Link>
      </nav>
      
      <div className="p-4 border-t border-indigo-900 mt-auto">
        <button className="flex items-center gap-3 px-3 py-2.5 w-full rounded-md hover:bg-indigo-900 transition-colors text-left group">
          <Settings size={20} className="text-indigo-400 group-hover:text-white transition-colors" />
          <span className="font-medium">Settings</span>
        </button>
      </div>
    </div>
  );
}
