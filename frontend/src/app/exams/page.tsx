import { Button } from "@/components/ui/button"
import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card"
import { Plus, Upload, UploadCloud, Search } from "lucide-react"

export default function Exams() {
  return (
    <div className="space-y-6">
      <div className="flex justify-between items-center bg-white p-6 rounded-xl border border-gray-200 shadow-sm">
        <div>
          <h2 className="text-2xl font-bold tracking-tight text-gray-900">Exams & Papers</h2>
          <p className="text-gray-500 mt-1">Manage question papers, answer keys, and student evaluations.</p>
        </div>
        <div className="flex space-x-3">
          <Button variant="outline" className="gap-2">
            <UploadCloud size={16} /> Bulk Upload
          </Button>
          <Button className="gap-2 bg-indigo-600 hover:bg-indigo-700">
            <Plus size={16} /> Create New Exam
          </Button>
        </div>
      </div>

      <div className="grid gap-6">
        <Card>
          <CardHeader className="flex flex-row items-center justify-between border-b pb-4 border-gray-100">
            <CardTitle className="text-lg">Active Exams</CardTitle>
            <div className="relative w-64">
              <Search className="absolute left-2.5 top-2.5 h-4 w-4 text-gray-500" />
              <input 
                type="text" 
                placeholder="Search exams..." 
                className="w-full pl-9 pr-4 py-2 text-sm border border-gray-300 rounded-md focus:outline-none focus:ring-2 focus:ring-indigo-500 focus:border-indigo-500"
              />
            </div>
          </CardHeader>
          <CardContent className="p-0">
            <div className="overflow-x-auto">
              <table className="w-full text-sm text-left">
                <thead className="text-xs text-gray-500 uppercase bg-gray-50 border-b">
                  <tr>
                    <th className="px-6 py-4 font-semibold">Exam Name</th>
                    <th className="px-6 py-4 font-semibold">Date</th>
                    <th className="px-6 py-4 font-semibold">Status</th>
                    <th className="px-6 py-4 font-semibold">Submissions</th>
                    <th className="px-6 py-4 font-semibold text-right">Actions</th>
                  </tr>
                </thead>
                <tbody className="divide-y divide-gray-100">
                  <tr className="hover:bg-gray-50 transition-colors">
                    <td className="px-6 py-4 font-medium text-gray-900">B.Tech CS - Sem 4 Midterms</td>
                    <td className="px-6 py-4 text-gray-600">March 14, 2026</td>
                    <td className="px-6 py-4">
                      <span className="bg-green-100 text-green-800 text-xs font-medium px-2.5 py-1 rounded-full border border-green-200">Evaluating</span>
                    </td>
                    <td className="px-6 py-4 text-gray-600">845 / 850</td>
                    <td className="px-6 py-4 text-right space-x-2">
                      <Button variant="outline" size="sm">Upload Key</Button>
                      <Button variant="secondary" size="sm">Evaluate</Button>
                    </td>
                  </tr>
                  <tr className="hover:bg-gray-50 transition-colors">
                    <td className="px-6 py-4 font-medium text-gray-900">Advanced Physics Final</td>
                    <td className="px-6 py-4 text-gray-600">March 10, 2026</td>
                    <td className="px-6 py-4">
                      <span className="bg-blue-100 text-blue-800 text-xs font-medium px-2.5 py-1 rounded-full border border-blue-200">Completed</span>
                    </td>
                    <td className="px-6 py-4 text-gray-600">420 / 420</td>
                    <td className="px-6 py-4 text-right space-x-2">
                      <Button variant="outline" size="sm">Results</Button>
                    </td>
                  </tr>
                  <tr className="hover:bg-gray-50 transition-colors">
                    <td className="px-6 py-4 font-medium text-gray-900">Machine Learning Quiz 1</td>
                    <td className="px-6 py-4 text-gray-600">March 22, 2026</td>
                    <td className="px-6 py-4">
                      <span className="bg-amber-100 text-amber-800 text-xs font-medium px-2.5 py-1 rounded-full border border-amber-200">Pending Uploads</span>
                    </td>
                    <td className="px-6 py-4 text-gray-600">0 / 150</td>
                    <td className="px-6 py-4 text-right space-x-2">
                        <Button variant="outline" size="sm" className="gap-1"><Upload size={14}/> Papers</Button>
                    </td>
                  </tr>
                </tbody>
              </table>
            </div>
          </CardContent>
        </Card>
      </div>
    </div>
  )
}
