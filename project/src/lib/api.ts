// Replace VITE_BACKEND_URL with your actual backend URL
const BACKEND_URL = import.meta.env.VITE_BACKEND_URL || 'http://localhost:3000/api';

export interface CreateTaskRequest {
  column_index: number;
  start_minute: number;
  duration: number;
  title: string;
  color: string;
}

export interface Task extends CreateTaskRequest {
  id: string;
  created_at: string;
  updated_at: string;
}

export const taskAPI = {
  // Fetch all tasks
  async getTasks(): Promise<Task[]> {
    const response = await fetch(`${BACKEND_URL}/tasks`);
    if (!response.ok) throw new Error('Failed to fetch tasks');
    return response.json();
  },

  // Create a new task
  async createTask(task: CreateTaskRequest): Promise<Task> {
    const response = await fetch(`${BACKEND_URL}/tasks`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(task),
    });
    if (!response.ok) throw new Error('Failed to create task');
    return response.json();
  },

  // Update a task
  async updateTask(id: string, updates: Partial<Task>): Promise<Task> {
    const response = await fetch(`${BACKEND_URL}/tasks/${id}`, {
      method: 'PATCH',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(updates),
    });
    if (!response.ok) throw new Error('Failed to update task');
    return response.json();
  },

  // Delete a task
  async deleteTask(id: string): Promise<void> {
    const response = await fetch(`${BACKEND_URL}/tasks/${id}`, {
      method: 'DELETE',
    });
    if (!response.ok) throw new Error('Failed to delete task');
  },
};
