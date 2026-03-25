import { Button } from "@/components/ui/button"
import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card"
import { CheckCircle, AlertTriangle, FileText, ArrowLeft, Download, ShieldCheck } from "lucide-react"
import Link from "next/link"

export default function EvaluationDetail({ params }: { params: { id: string } }) {
  return (
    <div className="space-y-6 max-w-5xl mx-auto">
      <div className="flex items-center gap-4">
        <Link href="/evaluations">
          <Button variant="ghost" size="icon" className="rounded-full">
            <ArrowLeft className="h-5 w-5" />
          </Button>
        </Link>
        <div>
          <h2 className="text-2xl font-bold tracking-tight text-gray-900">Evaluation Report: Sub-8492</h2>
          <p className="text-sm text-gray-500 mt-1">Student: John Doe • Physics Midterm Exam</p>
        </div>
        <div className="ml-auto flex gap-3">
          <Button variant="outline" className="gap-2">
            <Download size={16} /> Export PDF
          </Button>
        </div>
      </div>

      <div className="grid gap-6 md:grid-cols-3">
        <Card className="bg-indigo-600 border-indigo-700 text-white shadow-md">
          <CardHeader className="pb-2">
            <CardTitle className="text-indigo-100 text-sm font-medium">Final Score</CardTitle>
          </CardHeader>
          <CardContent>
            <div className="text-4xl font-bold">85 / 100</div>
            <p className="text-sm text-indigo-200 mt-2 font-medium">Grade B+</p>
          </CardContent>
        </Card>

        <Card>
          <CardHeader className="pb-2">
            <CardTitle className="text-gray-500 text-sm font-medium">AI Confidence Level</CardTitle>
          </CardHeader>
          <CardContent>
            <div className="flex items-center gap-3">
              <div className="text-3xl font-bold text-gray-900">92%</div>
              <ShieldCheck className="h-8 w-8 text-green-500" />
            </div>
            <p className="text-sm text-green-600 mt-2 font-medium flex items-center gap-1">
              <CheckCircle size={14} /> High Certainty No manual review required
            </p>
          </CardContent>
        </Card>
        
        <Card>
          <CardHeader className="pb-2">
            <CardTitle className="text-gray-500 text-sm font-medium">Evaluation Status</CardTitle>
          </CardHeader>
          <CardContent>
            <div className="text-xl font-bold text-gray-900 mt-1 mb-2">Completed</div>
            <div className="w-full bg-gray-100 rounded-full h-2 mb-2">
              <div className="bg-indigo-600 h-2 rounded-full w-full"></div>
            </div>
            <p className="text-xs text-gray-500">Processed in 1.2s</p>
          </CardContent>
        </Card>
      </div>

      <h3 className="text-xl font-semibold mt-8 mb-4">Question Breakdown</h3>
      
      <div className="space-y-4">
        <Card>
          <CardHeader className="bg-gray-50 border-b border-gray-100 py-4 flex flex-row items-center justify-between">
            <div className="font-semibold text-gray-900">Q1: Explain Newton's First Law of Motion.</div>
            <div className="px-3 py-1 bg-green-100 text-green-800 rounded-md text-sm font-bold border border-green-200">
              10 / 10 marks
            </div>
          </CardHeader>
          <CardContent className="p-6 grid md:grid-cols-2 gap-8">
            <div>
              <h4 className="text-sm font-medium text-gray-500 mb-2 uppercase tracking-wider">Student's Answer (OCR)</h4>
              <p className="p-4 bg-gray-50 rounded-lg text-sm border border-gray-100 text-gray-700 leading-relaxed">
                Newton's first law states that an object will remain at rest or in uniform motion in a straight line unless acted upon by an external force. This is also called the law of inertia.
              </p>
            </div>
            <div className="space-y-4">
              <div>
                <h4 className="text-sm font-medium text-gray-500 mb-2 uppercase tracking-wider">AI Feedback</h4>
                <div className="p-4 bg-indigo-50 border border-indigo-100 rounded-lg text-sm text-indigo-900">
                  <p className="font-semibold flex items-center gap-2 mb-1">
                    <CheckCircle className="h-4 w-4 text-green-600" /> Perfect Match
                  </p>
                  <p>The student correctly identified the core principle of inertia and the requirements for an external force.</p>
                </div>
              </div>
              
              <div>
                <h4 className="text-sm font-medium text-gray-500 mb-2 uppercase tracking-wider">Layer Scores</h4>
                <div className="grid grid-cols-2 gap-2 text-xs">
                  <div className="flex justify-between p-2 bg-gray-50 rounded border">
                    <span className="text-gray-500">Semantic</span>
                    <span className="font-semibold text-gray-900">0.98</span>
                  </div>
                  <div className="flex justify-between p-2 bg-gray-50 rounded border">
                    <span className="text-gray-500">Concept</span>
                    <span className="font-semibold text-gray-900">1.00</span>
                  </div>
                </div>
              </div>
            </div>
          </CardContent>
        </Card>
        
        <Card>
          <CardHeader className="bg-gray-50 border-b border-gray-100 py-4 flex flex-row items-center justify-between">
            <div className="font-semibold text-gray-900">Q2: Define Acceleration and provide its SI Unit.</div>
            <div className="px-3 py-1 bg-amber-100 text-amber-800 rounded-md text-sm font-bold border border-amber-200">
              5 / 10 marks
            </div>
          </CardHeader>
          <CardContent className="p-6 grid md:grid-cols-2 gap-8">
            <div>
              <h4 className="text-sm font-medium text-gray-500 mb-2 uppercase tracking-wider">Student's Answer (OCR)</h4>
              <p className="p-4 bg-gray-50 rounded-lg text-sm border border-gray-100 text-gray-700 leading-relaxed bg-red-50/50">
                Acceleration is the speed of an object. The unit is meters per second.
              </p>
            </div>
            <div className="space-y-4">
              <div>
                <h4 className="text-sm font-medium text-gray-500 mb-2 uppercase tracking-wider">AI Feedback</h4>
                <div className="p-4 bg-orange-50 border border-orange-100 rounded-lg text-sm text-orange-900">
                  <p className="font-semibold flex items-center gap-2 mb-1">
                    <AlertTriangle className="h-4 w-4 text-orange-600" /> Concept Missing
                  </p>
                  <p>Student confused speed with the <i>rate of change of velocity</i>. The SI unit provided (m/s) is for velocity, not acceleration (m/s²). Partial credit awarded for attempting kinematics context.</p>
                </div>
              </div>
              
              <div>
                <h4 className="text-sm font-medium text-gray-500 mb-2 uppercase tracking-wider">Layer Scores</h4>
                <div className="grid grid-cols-2 gap-2 text-xs">
                  <div className="flex justify-between p-2 bg-gray-50 rounded border">
                    <span className="text-gray-500">Semantic</span>
                    <span className="font-semibold text-red-600">0.42</span>
                  </div>
                  <div className="flex justify-between p-2 bg-gray-50 rounded border">
                    <span className="text-gray-500">Concept</span>
                    <span className="font-semibold text-red-600">0.00</span>
                  </div>
                  <div className="flex justify-between p-2 bg-gray-50 rounded border">
                    <span className="text-gray-500">Context</span>
                    <span className="font-semibold text-gray-900">0.85</span>
                  </div>
                </div>
              </div>
            </div>
          </CardContent>
        </Card>
      </div>
    </div>
  )
}
