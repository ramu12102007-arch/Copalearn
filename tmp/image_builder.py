import os
import subprocess

FONT_BOLD = "/usr/share/fonts/truetype/dejavu/DejaVuSans-Bold.ttf"
FONT_REGULAR = "/usr/share/fonts/truetype/dejavu/DejaVuSans.ttf"

class CanvasBuilder:
    def __init__(self, out_path, title, subtitle, active_tab="Insert", topic_badge="COPA Practical"):
        self.out_path = out_path
        self.cmd = ["convert", "-size", "1376x768", "xc:#0F172A"]
        
        # Header title bar
        self.cmd.extend(["-fill", "#1E3A8A", "-draw", "rectangle 0,0 1376,56"])
        self.cmd.extend(["-font", FONT_BOLD, "-pointsize", "19", "-fill", "white", "-draw", f'text 32,36 "Microsoft Word 2021 | {title}"'])
        self.cmd.extend(["-font", FONT_BOLD, "-pointsize", "13", "-fill", "#BAE6FD", "-draw", f'text 1160,36 "[{topic_badge}]"'])
        
        # Ribbon Bar
        self.cmd.extend(["-fill", "#F1F5F9", "-draw", "rectangle 0,56 1376,120"])
        tabs = ["File", "Home", "Insert", "Draw", "Design", "Layout", "References", "Table Design", "Format", "View"]
        tx = 25
        for t in tabs:
            if t == active_tab:
                self.cmd.extend(["-fill", "white", "-draw", f"roundrectangle {tx-8},64 {tx+len(t)*11+12},120 6,6"])
                self.cmd.extend(["-fill", "#1E3A8A", "-draw", f"rectangle {tx-8},116 {tx+len(t)*11+12},120"])
                self.cmd.extend(["-font", FONT_BOLD, "-pointsize", "13", "-fill", "#1E3A8A", "-draw", f'text {tx},96 "{t}"'])
            else:
                self.cmd.extend(["-font", FONT_REGULAR, "-pointsize", "13", "-fill", "#475569", "-draw", f'text {tx},96 "{t}"'])
            tx += len(t)*11 + 24
        
        # Breadcrumb bar
        self.cmd.extend(["-fill", "#E2E8F0", "-draw", "rectangle 0,120 1376,155"])
        self.cmd.extend(["-font", FONT_REGULAR, "-pointsize", "13", "-fill", "#334155", "-draw", f'text 32,143 "Active Operation: {subtitle}"'])
    
    def card(self, x1, y1, x2, y2, title, header_bg="#1E3A8A", body_bg="#FFFFFF"):
        self.cmd.extend(["-fill", body_bg, "-draw", f"roundrectangle {x1},{y1} {x2},{y2} 12,12"])
        self.cmd.extend(["-fill", header_bg, "-draw", f"roundrectangle {x1},{y1} {x2},{y1+48} 12,12"])
        self.cmd.extend(["-font", FONT_BOLD, "-pointsize", "15", "-fill", "white", "-draw", f'text {x1+20},{y1+31} "{title}"'])
        
    def text(self, x, y, msg, bold=False, size=13, color="#0F172A"):
        font = FONT_BOLD if bold else FONT_REGULAR
        self.cmd.extend(["-font", font, "-pointsize", str(size), "-fill", color, "-draw", f'text {x},{y} "{msg}"'])
        
    def rect(self, x1, y1, x2, y2, fill_col, stroke_col=None):
        if stroke_col:
            self.cmd.extend(["-fill", fill_col, "-stroke", stroke_col, "-draw", f"rectangle {x1},{y1} {x2},{y2}", "-stroke", "none"])
        else:
            self.cmd.extend(["-fill", fill_col, "-draw", f"rectangle {x1},{y1} {x2},{y2}"])

    def roundrect(self, x1, y1, x2, y2, fill_col, r=8, stroke_col=None):
        if stroke_col:
            self.cmd.extend(["-fill", fill_col, "-stroke", stroke_col, "-draw", f"roundrectangle {x1},{y1} {x2},{y2} {r},{r}", "-stroke", "none"])
        else:
            self.cmd.extend(["-fill", fill_col, "-draw", f"roundrectangle {x1},{y1} {x2},{y2} {r},{r}"])
            
    def button(self, x1, y1, x2, y2, label, bg="#1E3A8A", text_col="white"):
        self.cmd.extend(["-fill", bg, "-draw", f"roundrectangle {x1},{y1} {x2},{y2} 6,6"])
        self.cmd.extend(["-font", FONT_BOLD, "-pointsize", "13", "-fill", text_col, "-draw", f'text {x1+15},{y1+24} "{label}"'])
        
    def footer(self, caption):
        self.cmd.extend(["-fill", "#1E293B", "-draw", "rectangle 0,724 1376,768"])
        self.cmd.extend(["-font", FONT_BOLD, "-pointsize", "13", "-fill", "#38BDF8", "-draw", 'text 32,750 "COPA LEARN EDUCATIONAL GUIDE:"'])
        self.cmd.extend(["-font", FONT_REGULAR, "-pointsize", "13", "-fill", "#F8FAFC", "-draw", f'text 280,750 "{caption}"'])

    def save(self):
        os.makedirs(os.path.dirname(self.out_path), exist_ok=True)
        self.cmd.append(self.out_path)
        subprocess.run(self.cmd, check=True)
        print(f"Generated: {os.path.basename(self.out_path)}")

print("CanvasBuilder ready.")
