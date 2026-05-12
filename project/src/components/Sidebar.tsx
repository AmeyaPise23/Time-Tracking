import React, { useState } from 'react';
import { ChevronLeft, ChevronRight, Folder, Flag, Clock } from 'lucide-react';

interface SidebarProps {
  projects: Array<{ id: string; name: string; color?: string }>;
  milestones: Array<{ id: string; name: string; dueDate?: string }>;
  onSelectProject: (projectId: string) => void;
  onSelectMilestone: (milestoneId: string) => void;
  selectedView: 'board' | 'projects' | 'milestones' | 'timetracker';
  onViewChange: (view: 'board' | 'projects' | 'milestones' | 'timetracker') => void;
}

export const Sidebar: React.FC<SidebarProps> = ({
  projects,
  milestones,
  onSelectProject,
  onSelectMilestone,
  selectedView,
  onViewChange,
}) => {
  const [isCollapsed, setIsCollapsed] = useState(false);

  return (
    <div
      className={`${
        isCollapsed ? 'w-20' : 'w-80'
      } bg-slate-900 text-white h-screen flex flex-col border-r border-slate-700 transition-all duration-300`}
    >
      {/* Header */}
      <div className={`flex items-center ${isCollapsed ? 'justify-center' : 'justify-between'} p-4 border-b border-slate-700`}>
        {!isCollapsed && <h1 className="font-bold text-lg">Navigation</h1>}
        <button
          onClick={() => setIsCollapsed(!isCollapsed)}
          className={`p-1 hover:bg-slate-800 rounded-lg transition-colors ${isCollapsed ? 'w-full flex justify-center' : ''}`}
        >
          {isCollapsed ? <ChevronRight size={24} /> : <ChevronLeft size={20} />}
        </button>
      </div>

      {/* Content */}
      <div className="flex-1 overflow-y-auto">
        {/* Board View Button */}
        <div className={isCollapsed ? 'p-3' : 'p-4'}>
          <button
            onClick={() => onViewChange('board')}
            className={`${
              isCollapsed ? 'w-full flex justify-center p-3' : 'w-full text-left px-4 py-2'
            } rounded-lg transition-colors ${
              selectedView === 'board'
                ? 'bg-blue-600 text-white'
                : 'hover:bg-slate-800 text-slate-300'
            }`}
            title={isCollapsed ? 'Board' : ''}
          >
            {!isCollapsed ? (
              <span>📊 Board</span>
            ) : (
              <span className="text-2xl">📊</span>
            )}
          </button>
        </div>

        {/* Projects Section */}
        {!isCollapsed && (
          <div className="px-4 py-2">
            <button
              onClick={() => onViewChange('projects')}
              className={`w-full flex items-center gap-2 px-3 py-2 rounded-lg font-semibold transition-colors ${
                selectedView === 'projects'
                  ? 'bg-blue-600 text-white'
                  : 'text-slate-400 hover:text-slate-200 hover:bg-slate-800'
              }`}
            >
              <Folder size={18} />
              Projects
            </button>
            <div className="mt-2 space-y-1">
              {projects.map(project => (
                <button
                  key={project.id}
                  onClick={() => onSelectProject(project.id)}
                  className="w-full text-left px-4 py-2 text-sm rounded-lg text-slate-300 hover:bg-slate-800 hover:text-white transition-colors truncate"
                >
                  {project.color && (
                    <span
                      className="inline-block w-2 h-2 rounded-full mr-2"
                      style={{ backgroundColor: project.color }}
                    />
                  )}
                  {project.name}
                </button>
              ))}
            </div>
          </div>
        )}

        {isCollapsed && (
          <div className="p-3">
            <button
              onClick={() => onViewChange('projects')}
              className={`w-full flex justify-center p-3 rounded-lg transition-colors ${
                selectedView === 'projects'
                  ? 'bg-blue-600 text-white'
                  : 'text-slate-400 hover:text-slate-200 hover:bg-slate-800'
              }`}
              title="Projects"
            >
              <Folder size={24} />
            </button>
          </div>
        )}

        {/* Milestones Section */}
        {!isCollapsed && (
          <div className="px-4 py-2 border-t border-slate-700 mt-4 pt-4">
            <button
              onClick={() => onViewChange('milestones')}
              className={`w-full flex items-center gap-2 px-3 py-2 rounded-lg font-semibold transition-colors ${
                selectedView === 'milestones'
                  ? 'bg-blue-600 text-white'
                  : 'text-slate-400 hover:text-slate-200 hover:bg-slate-800'
              }`}
            >
              <Flag size={18} />
              Milestones
            </button>
            <div className="mt-2 space-y-1">
              {milestones.map(milestone => (
                <button
                  key={milestone.id}
                  onClick={() => onSelectMilestone(milestone.id)}
                  className="w-full text-left px-4 py-2 text-sm rounded-lg text-slate-300 hover:bg-slate-800 hover:text-white transition-colors"
                >
                  <div className="truncate">{milestone.name}</div>
                  {milestone.dueDate && (
                    <div className="text-xs text-slate-500">{milestone.dueDate}</div>
                  )}
                </button>
              ))}
            </div>
          </div>
        )}

        {isCollapsed && (
          <div className="p-3 border-t border-slate-700 mt-4 pt-4">
            <button
              onClick={() => onViewChange('milestones')}
              className={`w-full flex justify-center p-3 rounded-lg transition-colors ${
                selectedView === 'milestones'
                  ? 'bg-blue-600 text-white'
                  : 'text-slate-400 hover:text-slate-200 hover:bg-slate-800'
              }`}
              title="Milestones"
            >
              <Flag size={24} />
            </button>
          </div>
        )}

        {/* Time Tracker Section */}
        {!isCollapsed && (
          <div className="px-4 py-2 border-t border-slate-700 mt-4 pt-4">
            <button
              onClick={() => onViewChange('timetracker')}
              className={`w-full flex items-center gap-2 px-3 py-2 rounded-lg font-semibold transition-colors ${
                selectedView === 'timetracker'
                  ? 'bg-blue-600 text-white'
                  : 'text-slate-400 hover:text-slate-200 hover:bg-slate-800'
              }`}
            >
              <Clock size={18} />
              Time Tracker
            </button>
          </div>
        )}

        {isCollapsed && (
          <div className="p-3 border-t border-slate-700 mt-4 pt-4">
            <button
              onClick={() => onViewChange('timetracker')}
              className={`w-full flex justify-center p-3 rounded-lg transition-colors ${
                selectedView === 'timetracker'
                  ? 'bg-blue-600 text-white'
                  : 'text-slate-400 hover:text-slate-200 hover:bg-slate-800'
              }`}
              title="Time Tracker"
            >
              <Clock size={24} />
            </button>
          </div>
        )}
      </div>
    </div>
  );
};
