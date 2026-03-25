import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card"
import { BarChart, Users, FileText, CheckCircle } from "lucide-react"

export default function Dashboard() {
  return (
    <div className="space-y-6">
      <div className="flex justify-between items-center">
        <h2 className="text-3xl font-bold tracking-tight text-gray-900">Dashboard Overview</h2>
      </div>

      <div className="grid gap-6 md:grid-cols-2 lg:grid-cols-4">
        <Card>
          <CardHeader className="flex flex-row items-center justify-between pb-2 space-y-0">
            <CardTitle className="text-sm font-medium text-gray-500">Total Exams</CardTitle>
            <FileText className="h-4 w-4 text-indigo-600" />
          </CardHeader>
          <CardContent>
            <div className="text-2xl font-bold">128</div>
            <p className="text-xs text-green-600 font-medium flex items-center mt-1">
              +14% from last month
            </p>
          </CardContent>
        </Card>
        
        <Card>
          <CardHeader className="flex flex-row items-center justify-between pb-2 space-y-0">
            <CardTitle className="text-sm font-medium text-gray-500">Total Submissions</CardTitle>
            <Users className="h-4 w-4 text-indigo-600" />
          </CardHeader>
          <CardContent>
            <div className="text-2xl font-bold">10,482</div>
            <p className="text-xs text-green-600 font-medium flex items-center mt-1">
              +22% from last month
            </p>
          </CardContent>
        </Card>

        <Card>
          <CardHeader className="flex flex-row items-center justify-between pb-2 space-y-0">
            <CardTitle className="text-sm font-medium text-gray-500">Evaluations Completed</CardTitle>
            <CheckCircle className="h-4 w-4 text-indigo-600" />
          </CardHeader>
          <CardContent>
            <div className="text-2xl font-bold">9,214</div>
            <p className="text-xs text-gray-500 font-medium flex items-center mt-1">
              88% completion rate
            </p>
          </CardContent>
        </Card>

        <Card>
          <CardHeader className="flex flex-row items-center justify-between pb-2 space-y-0">
            <CardTitle className="text-sm font-medium text-gray-500">Avg. Confidence Score</CardTitle>
            <BarChart className="h-4 w-4 text-indigo-600" />
          </CardHeader>
          <CardContent>
            <div className="text-2xl font-bold">94.2%</div>
            <p className="text-xs text-green-600 font-medium flex items-center mt-1">
              +1.2% accuracy improvement
            </p>
          </CardContent>
        </Card>
      </div>

      <div className="grid gap-6 md:grid-cols-2 lg:grid-cols-7 mt-8">
        <Card className="col-span-4">
          <CardHeader>
            <CardTitle>Recent Activity</CardTitle>
          </CardHeader>
          <CardContent>
            <div className="space-y-8">
              {[1,2,3,4,5].map(i => (
                <div key={i} className="flex items-center">
                  <span className="flex h-9 w-9 items-center justify-center rounded-full bg-indigo-100">
                    <CheckCircle className="h-4 w-4 text-indigo-600" />
                  </span>
                  <div className="ml-4 space-y-1">
                    <p className="text-sm font-medium leading-none">AI Evaluation Completed</p>
                    <p className="text-sm text-gray-500">
                      Submission #84{92 - i} - Physics Midterm
                    </p>
                  </div>
                  <div className="ml-auto font-medium text-sm text-green-600">
                    + Score: {80 + i}/100
                  </div>
                </div>
              ))}
            </div>
          </CardContent>
        </Card>
        
        <Card className="col-span-3">
          <CardHeader>
            <CardTitle>Pending Human Review</CardTitle>
          </CardHeader>
          <CardContent>
            <div className="space-y-4">
               <div className="rounded-md border p-4 bg-orange-50 border-orange-100">
                 <div className="flex items-center gap-2 text-orange-800 font-semibold mb-1">
                    <span className="h-2 w-2 rounded-full bg-orange-500"></span>
                    Low Confidence: 62%
                 </div>
                 <p className="text-sm text-gray-600">Computer Science Final - Q4</p>
                 <button className="text-sm text-indigo-600 font-medium mt-2 hover:underline">Review Now &rarr;</button>
               </div>
               <div className="rounded-md border p-4 bg-orange-50 border-orange-100">
                 <div className="flex items-center gap-2 text-orange-800 font-semibold mb-1">
                    <span className="h-2 w-2 rounded-full bg-orange-500"></span>
                    Low Confidence: 58%
                 </div>
                 <p className="text-sm text-gray-600">History Essay 101</p>
                 <button className="text-sm text-indigo-600 font-medium mt-2 hover:underline">Review Now &rarr;</button>
               </div>
            </div>
          </CardContent>
        </Card>
      </div>
    </div>
  )
}
