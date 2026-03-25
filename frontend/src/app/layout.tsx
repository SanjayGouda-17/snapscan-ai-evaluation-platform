import type { Metadata } from "next";
import { Inter } from "next/font/google";
import "./globals.css";
import { Sidebar } from "@/components/layout/Sidebar";

const inter = Inter({ subsets: ["latin"] });

export const metadata: Metadata = {
  title: "SNAPSCAN | AI Paper Evaluation",
  description: "Enterprise automated paper evaluation platform.",
};

export default function RootLayout({
  children,
}: Readonly<{
  children: React.ReactNode;
}>) {
  return (
    <html lang="en">
      <body className={`${inter.className} bg-gray-50 text-gray-900 flex min-h-screen antialiased`}>
        <Sidebar />
        <div className="flex-1 flex flex-col min-h-screen overflow-hidden">
          <header className="h-16 bg-white border-b border-gray-200 flex items-center justify-between px-8 shadow-sm z-0">
            <h1 className="text-xl font-bold text-gray-800 tracking-tight">Institution Portal</h1>
            <div className="flex justify-end items-center gap-4">
              <div className="h-9 w-9 rounded-full bg-indigo-100 flex items-center justify-center text-indigo-700 font-bold border border-indigo-200 shadow-sm cursor-pointer hover:bg-indigo-200 transition-colors">
                A
              </div>
            </div>
          </header>
          <main className="flex-1 overflow-y-auto p-8 mb-10 pb-20">
            {children}
          </main>
        </div>
      </body>
    </html>
  );
}
