import os
import subprocess

OUT_DIR = "app/src/main/assets/practical/ch9"
os.makedirs(OUT_DIR, exist_ok=True)

FONT_BOLD = "/usr/share/fonts/truetype/dejavu/DejaVuSans-Bold.ttf"
FONT_REGULAR = "/usr/share/fonts/truetype/dejavu/DejaVuSans.ttf"
FONT_ITALIC = "/usr/share/fonts/truetype/dejavu/DejaVuSans.ttf"

def base_cmd():
    return ["convert", "-size", "1376x768", "xc:#0F172A"]

def add_header(cmd, title, subtitle, active_tab="Insert", topic_badge="COPA Practical 9"):
    # App title bar
    cmd.append("-fill '#1E3A8A' -draw 'rectangle 0,0 1376,56'")
    cmd.append(f"-font {FONT_BOLD} -pointsize 19 -fill white -draw 'text 32,36 \"Microsoft Word 2021 | {title}\"'")
    cmd.append(f"-font {FONT_BOLD} -pointsize 13 -fill '#BAE6FD' -draw 'text 1160,36 \"[{topic_badge}]\"'")
    
    # Ribbon Bar
    cmd.append("-fill '#F1F5F9' -draw 'rectangle 0,56 1376,120'")
    tabs = ["File", "Home", "Insert", "Draw", "Design", "Layout", "References", "Table Design", "View"]
    tx = 30
    for t in tabs:
        if t == active_tab:
            cmd.append(f"-fill white -draw 'roundrectangle {tx-10},64 {tx+len(t)*11+14},120 6,6'")
            cmd.append(f"-fill '#1E3A8A' -draw 'rectangle {tx-10},116 {tx+len(t)*11+14},120'")
            cmd.append(f"-font {FONT_BOLD} -pointsize 14 -fill '#1E3A8A' -draw 'text {tx},96 \"{t}\"'")
        else:
            cmd.append(f"-font {FONT_REGULAR} -pointsize 14 -fill '#475569' -draw 'text {tx},96 \"{t}\"'")
        tx += len(t)*11 + 28
    
    # Breadcrumb bar
    cmd.append("-fill '#E2E8F0' -draw 'rectangle 0,120 1376,155'")
    cmd.append(f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 32,143 \"Active Operation: {subtitle}\"'")

def add_footer(cmd, caption_text):
    cmd.append("-fill '#1E293B' -draw 'rectangle 0,724 1376,768'")
    cmd.append(f"-font {FONT_BOLD} -pointsize 13 -fill '#38BDF8' -draw 'text 32,750 \"COPA LEARN EDUCATIONAL GUIDE:\"'")
    cmd.append(f"-font {FONT_REGULAR} -pointsize 13 -fill '#F8FAFC' -draw 'text 280,750 \"{caption_text}\"'")

def generate_ch9_images():
    images = [
        # 1. Convert text to table
        (
            "ch9_t1_convert_text_to_table.jpg",
            "Convert Text to Table",
            "Insert > Table > Convert Text to Table...",
            "Insert",
            "Topic 9.1",
            [
                # Left dialog panel
                "-fill '#FFFFFF' -draw 'roundrectangle 40,175 720,705 12,12'",
                "-fill '#1E3A8A' -draw 'roundrectangle 40,175 720,225 12,12'",
                f"-font {FONT_BOLD} -pointsize 16 -fill white -draw 'text 60,208 \"Convert Text to Table Dialog Box\"'",
                # Dialog content
                "-fill '#F8FAFC' -draw 'roundrectangle 60,245 700,360 8,8'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#0F172A' -draw 'text 80,275 \"Table Size Configuration:\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 100,305 \"Number of columns:   [ 4  ▲▼ ]    (Auto-detected)\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 100,335 \"Number of rows:      [ 5      ]    (Based on records)\"'",
                # Delimiter options
                "-fill '#F8FAFC' -draw 'roundrectangle 60,375 700,530 8,8'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#0F172A' -draw 'text 80,405 \"Separate text at (Delimiters):\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#64748B' -draw 'text 100,435 \"( ) Paragraphs\"'",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#1E3A8A' -draw 'text 100,465 \"(•) Tabs  /  (•) Commas (CSV format)\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#64748B' -draw 'text 100,495 \"( ) Other delimiter: [ - ]\"'",
                # Action buttons
                "-fill '#1E3A8A' -draw 'roundrectangle 460,650 560,690 6,6'",
                f"-font {FONT_BOLD} -pointsize 13 -fill white -draw 'text 490,675 \"OK\"'",
                "-fill '#E2E8F0' -draw 'roundrectangle 580,650 680,690 6,6'",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#334155' -draw 'text 595,675 \"Cancel\"'",
                # Right preview panel
                "-fill '#FFFFFF' -draw 'roundrectangle 745,175 1336,705 12,12'",
                "-fill '#0284C7' -draw 'roundrectangle 745,175 1336,225 12,12'",
                f"-font {FONT_BOLD} -pointsize 16 -fill white -draw 'text 765,208 \"Step-by-Step Practical Demonstration\"'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#0F172A' -draw 'text 770,265 \"[Step 1] Raw Delimited Text:\"'",
                "-fill '#F1F5F9' -draw 'roundrectangle 770,280 1310,360 6,6'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#0F172A' -draw 'text 790,305 \"RollNo, StudentName, TradeName, Score%\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#0F172A' -draw 'text 790,328 \"101, Rahul Sharma, COPA, 88%\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#0F172A' -draw 'text 790,350 \"102, Priya Patel, COPA, 94%\"'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#0F172A' -draw 'text 770,400 \"[Step 2] Converted Table Result:\"'",
                # Table graphic
                "-fill '#0284C7' -draw 'rectangle 770,415 1310,445'",
                f"-font {FONT_BOLD} -pointsize 12 -fill white -draw 'text 785,435 \"Roll No | Student Name   | Trade | Score\"'",
                "-fill '#F8FAFC' -draw 'rectangle 770,445 1310,475'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#0F172A' -draw 'text 785,465 \"101     | Rahul Sharma   | COPA  | 88%\"'",
                "-fill '#FFFFFF' -draw 'rectangle 770,475 1310,505'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#0F172A' -draw 'text 785,495 \"102     | Priya Patel    | COPA  | 94%\"'",
                # Exam pro tip
                "-fill '#FEF3C7' -stroke '#F59E0B' -draw 'roundrectangle 770,540 1310,685 8,8' -stroke none",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#B45309' -draw 'text 790,570 \"★ COPA EXAM KEY POINT:\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#78350F' -draw 'text 790,600 \"• Ensure uniform delimiters (commas or tabs) in every row.\" '",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#78350F' -draw 'text 790,625 \"• If a comma is missing, data shifts into the wrong column.\" '",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#78350F' -draw 'text 790,650 \"• Shortcut: Press Alt + N, T, V to trigger Convert Text to Table directly.\" '"
            ],
            "Converting raw comma/tab separated text into a structured Word table with auto-detected columns."
        ),
        # 2. Convert table to text
        (
            "ch9_t1_convert_table_to_text.jpg",
            "Convert Table to Text",
            "Table Tools > Layout > Data > Convert to Text",
            "Layout",
            "Topic 9.1",
            [
                "-fill '#FFFFFF' -draw 'roundrectangle 40,175 720,705 12,12'",
                "-fill '#1E3A8A' -draw 'roundrectangle 40,175 720,225 12,12'",
                f"-font {FONT_BOLD} -pointsize 16 -fill white -draw 'text 60,208 \"Convert Table to Text Dialog Box\"'",
                "-fill '#F8FAFC' -draw 'roundrectangle 60,250 700,500 8,8'",
                f"-font {FONT_BOLD} -pointsize 15 -fill '#0F172A' -draw 'text 80,285 \"Separate text with:\"'",
                f"-font {FONT_REGULAR} -pointsize 14 -fill '#334155' -draw 'text 100,325 \"( ) Paragraph marks\"'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#0284C7' -draw 'text 100,365 \"(•) Tabs  (Creates tabbed column alignment)\"'",
                f"-font {FONT_REGULAR} -pointsize 14 -fill '#334155' -draw 'text 100,405 \"( ) Commas (Export to standard CSV)\"'",
                f"-font {FONT_REGULAR} -pointsize 14 -fill '#334155' -draw 'text 100,445 \"( ) Other delimiter: [ ; ]\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#0284C7' -draw 'text 100,480 \"[✓] Convert nested tables\"'",
                "-fill '#1E3A8A' -draw 'roundrectangle 460,630 560,670 6,6'",
                f"-font {FONT_BOLD} -pointsize 13 -fill white -draw 'text 495,655 \"OK\"'",
                # Right panel
                "-fill '#FFFFFF' -draw 'roundrectangle 745,175 1336,705 12,12'",
                "-fill '#0284C7' -draw 'roundrectangle 745,175 1336,225 12,12'",
                f"-font {FONT_BOLD} -pointsize 16 -fill white -draw 'text 765,208 \"Table to Text Conversion Output\"'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#0F172A' -draw 'text 770,265 \"Original Table in Document:\"'",
                "-fill '#0284C7' -draw 'rectangle 770,285 1310,315'",
                f"-font {FONT_BOLD} -pointsize 12 -fill white -draw 'text 785,305 \"ID    | Hardware Item    | Qty  | Unit Price\"'",
                "-fill '#F8FAFC' -draw 'rectangle 770,315 1310,345'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#0F172A' -draw 'text 785,335 \"1     | USB Keyboard     | 10   | Rs. 450\"'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#0F172A' -draw 'text 770,390 \"Exported Text Result (Tab Separated):\"'",
                "-fill '#F1F5F9' -draw 'roundrectangle 770,410 1310,510 6,6'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#0F172A' -draw 'text 790,440 \"ID → Hardware Item → Qty → Unit Price\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#0F172A' -draw 'text 790,475 \"1  → USB Keyboard  → 10  → Rs. 450\"'",
                "-fill '#EFF6FF' -stroke '#3B82F6' -draw 'roundrectangle 770,540 1310,680 8,8' -stroke none",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#1E40AF' -draw 'text 790,570 \"PRACTICAL APPLICATION:\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#1E3A8A' -draw 'text 790,600 \"• Allows extracting data from Word tables into Notepad or CSV.\" '",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#1E3A8A' -draw 'text 790,625 \"• Choose Tabs to retain columns in text editors without borders.\" '",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#1E3A8A' -draw 'text 790,650 \"• Removes all table formatting while keeping textual contents safe.\" '"
            ],
            "Convert Table to Text dialog box allowing separation by Paragraphs, Tabs, Commas, or Custom characters."
        ),
        # 3. Create tables by specifying rows and columns
        (
            "ch9_t1_create_table_rows_cols.jpg",
            "Create Tables: Rows & Columns",
            "Insert > Table > Insert Table...",
            "Insert",
            "Topic 9.1",
            [
                # Left panel: Visual Grid Selector
                "-fill '#FFFFFF' -draw 'roundrectangle 40,175 720,705 12,12'",
                "-fill '#1E3A8A' -draw 'roundrectangle 40,175 720,225 12,12'",
                f"-font {FONT_BOLD} -pointsize 16 -fill white -draw 'text 60,208 \"Method 1: Interactive Table Grid (10x8)\"'",
                "-fill '#F8FAFC' -draw 'roundrectangle 60,250 700,480 8,8'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#0284C7' -draw 'text 80,280 \"Dragging cursor over grid: 5x4 Table selected\"'",
                # draw mini grid boxes
                "".join([f"-fill '#38BDF8' -stroke '#0284C7' -draw 'rectangle {80+c*30},{300+r*30} {105+c*30},{325+r*30}' " for r in range(4) for c in range(5)]),
                "".join([f"-fill '#FFFFFF' -stroke '#CBD5E1' -draw 'rectangle {80+c*30},{300+r*30} {105+c*30},{325+r*30}' " for r in range(4, 7) for c in range(5, 8)]),
                "-stroke none",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#64748B' -draw 'text 80,450 \"Quick creation up to 10 columns by 8 rows without typing numbers.\"'",
                # Right panel: Insert Table dialog box
                "-fill '#FFFFFF' -draw 'roundrectangle 745,175 1336,705 12,12'",
                "-fill '#0284C7' -draw 'roundrectangle 745,175 1336,225 12,12'",
                f"-font {FONT_BOLD} -pointsize 16 -fill white -draw 'text 765,208 \"Method 2: Insert Table Dialog Box (Any Size)\"'",
                "-fill '#F8FAFC' -draw 'roundrectangle 765,250 1315,500 8,8'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#0F172A' -draw 'text 785,280 \"Table size specifications:\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 810,315 \"Number of columns:   [ 6   ▲▼ ]\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 810,350 \"Number of rows:      [ 25  ▲▼ ]\"'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#0F172A' -draw 'text 785,395 \"AutoFit behavior:\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 810,425 \"(•) Fixed column width:  [ Auto  ▲▼ ]\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 810,455 \"( ) AutoFit to contents\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 810,485 \"( ) AutoFit to window\"'",
                "-fill '#FEF3C7' -stroke '#F59E0B' -draw 'roundrectangle 765,525 1315,680 8,8' -stroke none",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#B45309' -draw 'text 785,555 \"COPA EXAM COMPARISON:\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#78350F' -draw 'text 785,585 \"• Table Grid is best for small tables up to 10x8.\" '",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#78350F' -draw 'text 785,615 \"• Insert Table dialog handles large tables (e.g. 15 columns x 100 rows).\" '",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#78350F' -draw 'text 785,645 \"• AutoFit to Contents wraps columns strictly around cell content.\" '"
            ],
            "Creating tables using the interactive visual grid selector and the numeric Insert Table dialog box."
        ),
        # 4. Clear examples of table structures
        (
            "ch9_t1_table_structures_example.jpg",
            "Anatomy of Word Table Structure",
            "Layout, Handles, Gridlines & Cell Boundaries",
            "Table Design",
            "Topic 9.1",
            [
                "-fill '#FFFFFF' -draw 'roundrectangle 40,175 1336,705 12,12'",
                "-fill '#1E3A8A' -draw 'roundrectangle 40,175 1336,225 12,12'",
                f"-font {FONT_BOLD} -pointsize 16 -fill white -draw 'text 60,208 \"Comprehensive Anatomy of a Microsoft Word Table\"'",
                # Table drawing with components
                "-fill '#0284C7' -draw 'rectangle 120,310 900,360'",
                f"-font {FONT_BOLD} -pointsize 14 -fill white -draw 'text 140,340 \"Header Row (Repeats across pages / Formatted Style)\"'",
                "-fill '#F8FAFC' -stroke '#CBD5E1' -draw 'rectangle 120,360 900,420'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#0F172A' -draw 'text 140,395 \"Data Row 1 (Alternating / Banded row style)\"'",
                "-fill '#FFFFFF' -stroke '#CBD5E1' -draw 'rectangle 120,420 900,480'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#0F172A' -draw 'text 140,455 \"Data Row 2 (Standard editable table cell)\"'",
                "-fill '#F8FAFC' -stroke '#CBD5E1' -draw 'rectangle 120,480 900,540' -stroke none",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#0F172A' -draw 'text 140,515 \"Data Row 3 (Contains text, numerals or currency)\"'",
                # Handles
                "-fill '#0F172A' -draw 'roundrectangle 85,275 115,305 4,4'",
                f"-font {FONT_BOLD} -pointsize 16 -fill white -draw 'text 93,297 \"✛\"'",
                "-fill '#0F172A' -draw 'rectangle 905,545 920,560'",
                # Annotations & Callouts
                f"-font {FONT_BOLD} -pointsize 13 -fill '#DC2626' -draw 'text 125,270 \"↖ [Table Move Handle]: Selects entire table & moves it on page\"'",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#DC2626' -draw 'text 720,590 \"[Table Resize Handle] ↘ Drag to resize entire table proportion\"'",
                # Callout cards on right
                "-fill '#F1F5F9' -draw 'roundrectangle 940,260 1310,670 8,8'",
                f"-font {FONT_BOLD} -pointsize 15 -fill '#1E3A8A' -draw 'text 960,295 \"Key Structural Elements:\"'",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#0284C7' -draw 'text 960,335 \"1. Cell:\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#334155' -draw 'text 960,360 \"Intersection of a row & column; basic unit of data.\" '",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#0284C7' -draw 'text 960,400 \"2. Gridlines:\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#334155' -draw 'text 960,425 \"Non-printing dotted lines showing cell boundaries.\" '",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#0284C7' -draw 'text 960,465 \"3. End-of-Cell Marks:\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#334155' -draw 'text 960,490 \"Currency-like symbol (¤) displayed when Show/Hide is ON.\" '",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#0284C7' -draw 'text 960,530 \"4. Navigation Keys:\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#334155' -draw 'text 960,555 \"• Tab: Moves to next cell (adds row at last cell).\" '",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#334155' -draw 'text 960,580 \"• Shift + Tab: Moves to previous cell.\" '",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#334155' -draw 'text 960,605 \"• Alt + Home / Alt + End: First / Last cell in row.\" '"
            ],
            "Structural components of a Word table including move handle, resize handle, header row, and cell boundaries."
        ),
        # 5. Sort table data
        (
            "ch9_t2_sort_table_data.jpg",
            "Sort Table Data",
            "Table Tools > Layout > Data > Sort",
            "Layout",
            "Topic 9.2",
            [
                "-fill '#FFFFFF' -draw 'roundrectangle 40,175 720,705 12,12'",
                "-fill '#1E3A8A' -draw 'roundrectangle 40,175 720,225 12,12'",
                f"-font {FONT_BOLD} -pointsize 16 -fill white -draw 'text 60,208 \"Sort Table Dialog Box\"'",
                "-fill '#F8FAFC' -draw 'roundrectangle 60,250 700,520 8,8'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#0F172A' -draw 'text 80,280 \"Sort criteria levels (Up to 3 levels):\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 90,320 \"1. Sort by:  [ Marks Obtained  ▼ ]  Type: [ Number ▼ ]  (•) Descending\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 90,365 \"2. Then by:  [ Student Name    ▼ ]  Type: [ Text   ▼ ]  (•) Ascending\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 90,410 \"3. Then by:  [ Roll Number     ▼ ]  Type: [ Number ▼ ]  ( ) Ascending\"'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#1E3A8A' -draw 'text 80,465 \"My list has:\"'",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#0284C7' -draw 'text 100,495 \"(•) Header row   [✓ Prevents header from being sorted into data!]\"'",
                "-fill '#1E3A8A' -draw 'roundrectangle 460,630 560,670 6,6'",
                f"-font {FONT_BOLD} -pointsize 13 -fill white -draw 'text 495,655 \"OK\"'",
                # Right panel
                "-fill '#FFFFFF' -draw 'roundrectangle 745,175 1336,705 12,12'",
                "-fill '#0284C7' -draw 'roundrectangle 745,175 1336,225 12,12'",
                f"-font {FONT_BOLD} -pointsize 16 -fill white -draw 'text 765,208 \"Before vs After Sorting Table\"'",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#0F172A' -draw 'text 765,260 \"Sorted Result (Marks Descending):\"'",
                "-fill '#0284C7' -draw 'rectangle 765,280 1315,310'",
                f"-font {FONT_BOLD} -pointsize 12 -fill white -draw 'text 780,300 \"Rank | Name            | Trade | Score\"'",
                "-fill '#DCFCE7' -draw 'rectangle 765,310 1315,340'",
                f"-font {FONT_BOLD} -pointsize 12 -fill '#166534' -draw 'text 780,330 \"1    | Amit Verma      | COPA  | 98% (Highest)\"'",
                "-fill '#FFFFFF' -draw 'rectangle 765,340 1315,370'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#0F172A' -draw 'text 780,360 \"2    | Priya Patel     | COPA  | 94%\"'",
                "-fill '#FFFFFF' -draw 'rectangle 765,370 1315,400'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#0F172A' -draw 'text 780,390 \"3    | Rahul Sharma    | COPA  | 88%\"'",
                "-fill '#FEF3C7' -stroke '#F59E0B' -draw 'roundrectangle 765,440 1315,670 8,8' -stroke none",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#B45309' -draw 'text 785,470 \"EXAM RULES FOR SORTING:\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#78350F' -draw 'text 785,500 \"• Always verify (•) Header row is checked to avoid scrambling title row.\" '",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#78350F' -draw 'text 785,530 \"• Types supported: Text, Number, and Date.\" '",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#78350F' -draw 'text 785,560 \"• Multi-level sorting resolves tie-breakers automatically.\" '",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#78350F' -draw 'text 785,590 \"• You can sort a single column without affecting other columns by selecting it.\" '"
            ],
            "Sort dialog in Microsoft Word illustrating multi-level sorting (Text, Number, Date) and Header row protection."
        ),
        # 6. Cell margins and spacing
        (
            "ch9_t2_cell_margins_spacing.jpg",
            "Cell Margins & Cell Spacing",
            "Table Tools > Layout > Alignment > Cell Margins",
            "Layout",
            "Topic 9.2",
            [
                "-fill '#FFFFFF' -draw 'roundrectangle 40,175 720,705 12,12'",
                "-fill '#1E3A8A' -draw 'roundrectangle 40,175 720,225 12,12'",
                f"-font {FONT_BOLD} -pointsize 16 -fill white -draw 'text 60,208 \"Table Options: Cell Margins & Spacing\"'",
                "-fill '#F8FAFC' -draw 'roundrectangle 60,250 700,520 8,8'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#0F172A' -draw 'text 80,285 \"Default cell margins (Internal Padding):\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 100,320 \"Top:    [ 0.1 cm ▲▼ ]       Bottom: [ 0.1 cm ▲▼ ]\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 100,360 \"Left:   [ 0.19 cm ▲▼ ]      Right:  [ 0.19 cm ▲▼ ]\"'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#0F172A' -draw 'text 80,410 \"Default cell spacing (Gap between cells):\"'",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#0284C7' -draw 'text 100,445 \"[✓] Allow spacing between cells: [ 0.2 cm ▲▼ ]\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#64748B' -draw 'text 100,480 \"Creates distinctive grid tiles with visual space between all borders.\"'",
                "-fill '#1E3A8A' -draw 'roundrectangle 460,630 560,670 6,6'",
                f"-font {FONT_BOLD} -pointsize 13 -fill white -draw 'text 495,655 \"OK\"'",
                # Right visual comparison
                "-fill '#FFFFFF' -draw 'roundrectangle 745,175 1336,705 12,12'",
                "-fill '#0284C7' -draw 'roundrectangle 745,175 1336,225 12,12'",
                f"-font {FONT_BOLD} -pointsize 16 -fill white -draw 'text 765,208 \"Visual Difference: Margins vs Spacing\"'",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#0F172A' -draw 'text 765,260 \"1. Cell Margin (Internal text breathing room):\"'",
                "-fill '#E2E8F0' -stroke '#0284C7' -draw 'rectangle 765,285 1050,365'",
                "-fill '#FFFFFF' -stroke '#94A3B8' -draw 'rectangle 780,298 1035,352' -stroke none",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#0F172A' -draw 'text 820,330 \"Content stays inside margin\"'",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#0F172A' -draw 'text 765,400 \"2. Cell Spacing (Gap between separate cells):\"'",
                "-fill '#E0F2FE' -stroke '#0284C7' -draw 'roundrectangle 765,425 890,495 6,6'",
                "-fill '#E0F2FE' -stroke '#0284C7' -draw 'roundrectangle 910,425 1035,495 6,6'",
                "-fill '#E0F2FE' -stroke '#0284C7' -draw 'roundrectangle 1055,425 1180,495 6,6' -stroke none",
                f"-font {FONT_BOLD} -pointsize 12 -fill '#0369A1' -draw 'text 800,465 \"Cell A\"'",
                f"-font {FONT_BOLD} -pointsize 12 -fill '#0369A1' -draw 'text 945,465 \"Cell B\"'",
                f"-font {FONT_BOLD} -pointsize 12 -fill '#0369A1' -draw 'text 1090,465 \"Cell C\"'",
                f"-font {FONT_BOLD} -pointsize 12 -fill '#DC2626' -draw 'text 895,520 \"↔ 0.2 cm spacing gap between cells\"'",
                "-fill '#F8FAFC' -draw 'roundrectangle 765,550 1315,670 6,6'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#334155' -draw 'text 785,585 \"• Margins adjust distance from cell border to cell text inside.\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#334155' -draw 'text 785,615 \"• Spacing creates distinct visible empty gaps between neighboring cells.\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#334155' -draw 'text 785,645 \"• Access via Table Tools > Layout > Alignment group > Cell Margins.\"' "
            ],
            "Configuring cell margins (internal padding) and cell spacing (gap between cells) via Table Options."
        ),
        # 7. Merge and split cells
        (
            "ch9_t2_merge_split_cells.jpg",
            "Merge and Split Table Cells",
            "Table Tools > Layout > Merge > Merge Cells / Split Cells",
            "Layout",
            "Topic 9.2",
            [
                "-fill '#FFFFFF' -draw 'roundrectangle 40,175 720,705 12,12'",
                "-fill '#1E3A8A' -draw 'roundrectangle 40,175 720,225 12,12'",
                f"-font {FONT_BOLD} -pointsize 16 -fill white -draw 'text 60,208 \"1. Merge Cells (Combine Multiple into One)\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 60,260 \"Select 3 adjacent cells in the top row and click 'Merge Cells':\"'",
                "-fill '#0284C7' -draw 'rectangle 60,285 680,345'",
                f"-font {FONT_BOLD} -pointsize 15 -fill white -draw 'text 180,320 \"GOVERNMENT ITI COPA EXAMINATION 2024\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#059669' -draw 'text 60,375 \"✓ 3 separate cells unified into 1 full-width header banner cell.\"'",
                # Split Cells dialog
                "-fill '#F8FAFC' -draw 'roundrectangle 60,410 680,680 8,8'",
                f"-font {FONT_BOLD} -pointsize 15 -fill '#0F172A' -draw 'text 80,440 \"Split Cells Dialog Box:\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 100,480 \"Number of columns:   [ 2  ▲▼ ]\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 100,520 \"Number of rows:      [ 2  ▲▼ ]\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 100,560 \"[✓] Merge cells before split\"'",
                "-fill '#1E3A8A' -draw 'roundrectangle 460,610 560,650 6,6'",
                f"-font {FONT_BOLD} -pointsize 13 -fill white -draw 'text 495,635 \"OK\"'",
                # Right panel
                "-fill '#FFFFFF' -draw 'roundrectangle 745,175 1336,705 12,12'",
                "-fill '#0284C7' -draw 'roundrectangle 745,175 1336,225 12,12'",
                f"-font {FONT_BOLD} -pointsize 16 -fill white -draw 'text 765,208 \"2. Split Cells Demonstration\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#0F172A' -draw 'text 765,260 \"Single cell divided into 2 Columns x 2 Rows:\"'",
                "-fill '#EFF6FF' -stroke '#0284C7' -draw 'rectangle 765,285 1050,425'",
                "-stroke '#0284C7' -draw 'line 907,285 907,425'",
                "-stroke '#0284C7' -draw 'line 765,355 1050,355' -stroke none",
                f"-font {FONT_BOLD} -pointsize 12 -fill '#1E3A8A' -draw 'text 800,325 \"Sub-Col 1\"'",
                f"-font {FONT_BOLD} -pointsize 12 -fill '#1E3A8A' -draw 'text 945,325 \"Sub-Col 2\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#334155' -draw 'text 800,395 \"Theory\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#334155' -draw 'text 945,395 \"Practical\"'",
                "-fill '#FEF3C7' -stroke '#F59E0B' -draw 'roundrectangle 765,460 1315,670 8,8' -stroke none",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#B45309' -draw 'text 785,490 \"SUMMARY FOR PRACTICAL EXAMS:\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#78350F' -draw 'text 785,520 \"• Merge Cells: Requires 2 or more selected cells.\" '",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#78350F' -draw 'text 785,550 \"• Split Cells: Can divide 1 single cell into multiple rows/columns.\" '",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#78350F' -draw 'text 785,580 \"• Split Table: Divides the table horizontally at cursor position.\" '",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#78350F' -draw 'text 785,610 \"• Available via Layout tab or Right-click context menu.\" '"
            ],
            "Demonstration of Merging cells for title banners and Splitting cells into sub-columns and rows."
        ),
        # 8. Resize tables rows columns
        (
            "ch9_t2_resize_rows_cols.jpg",
            "Resize Tables, Rows & Columns",
            "Table Tools > Layout > Cell Size > AutoFit / Height / Width",
            "Layout",
            "Topic 9.2",
            [
                "-fill '#FFFFFF' -draw 'roundrectangle 40,175 720,705 12,12'",
                "-fill '#1E3A8A' -draw 'roundrectangle 40,175 720,225 12,12'",
                f"-font {FONT_BOLD} -pointsize 16 -fill white -draw 'text 60,208 \"Cell Size & AutoFit Options\"'",
                "-fill '#F8FAFC' -draw 'roundrectangle 60,250 700,430 8,8'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#0F172A' -draw 'text 80,285 \"Row & Column Dimensions Controls:\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 100,325 \"Row Height:     [ 0.8 cm  ▲▼ ]\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 100,365 \"Column Width:   [ 3.5 cm  ▲▼ ]\"'",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#0284C7' -draw 'text 100,405 \"[ Distribute Rows ]   [ Distribute Columns ]\"'",
                "-fill '#F8FAFC' -draw 'roundrectangle 60,450 700,680 8,8'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#0F172A' -draw 'text 80,480 \"AutoFit 3 Modes:\"'",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#0284C7' -draw 'text 100,515 \"1. AutoFit Contents: Column width matches text width.\"'",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#0284C7' -draw 'text 100,555 \"2. AutoFit Window: Table stretches to left & right margins.\"'",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#0284C7' -draw 'text 100,595 \"3. Fixed Column Width: Columns stay locked even if text wraps.\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#64748B' -draw 'text 100,640 \"Accessed via Layout tab > Cell Size group > AutoFit dropdown.\"'",
                # Right panel
                "-fill '#FFFFFF' -draw 'roundrectangle 745,175 1336,705 12,12'",
                "-fill '#0284C7' -draw 'roundrectangle 745,175 1336,225 12,12'",
                f"-font {FONT_BOLD} -pointsize 16 -fill white -draw 'text 765,208 \"Mouse Resizing & Ruler Adjustments\"'",
                "-fill '#E2E8F0' -draw 'rectangle 765,260 1315,290'",
                f"-font {FONT_BOLD} -pointsize 12 -fill '#334155' -draw 'text 780,280 \"|--- 1 ---|--- 2 ---|--- 3 ---|--- 4 ---| (Horizontal Ruler Grid)\"'",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#0F172A' -draw 'text 765,320 \"Interactive Mouse Hover Indicators:\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 790,355 \"↔ Column Boundary Pointer: Drag border left or right.\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 790,390 \"↕ Row Boundary Pointer: Drag row line up or down.\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 790,425 \"↘ Table Resize Handle: Drag bottom-right corner to scale entire table.\"'",
                "-fill '#EFF6FF' -stroke '#3B82F6' -draw 'roundrectangle 765,470 1315,670 8,8' -stroke none",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#1E40AF' -draw 'text 785,500 \"DISTRIBUTE TOOLS:\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#1E3A8A' -draw 'text 785,530 \"• Distribute Rows: Makes all selected rows exactly the same height.\" '",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#1E3A8A' -draw 'text 785,560 \"• Distribute Columns: Makes all selected columns equal width evenly.\" '",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#1E3A8A' -draw 'text 785,590 \"• Eliminates ragged uneven columns with a single click.\" '",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#1E3A8A' -draw 'text 785,620 \"• Essential for professional clean report presentation.\" '"
            ],
            "Resizing rows and columns using AutoFit options, dimension spinners, and ruler markers."
        ),
        # 9. Split tables
        (
            "ch9_t2_split_tables.jpg",
            "Split Table into Two Tables",
            "Table Tools > Layout > Merge > Split Table (Ctrl+Shift+Enter)",
            "Layout",
            "Topic 9.2",
            [
                "-fill '#FFFFFF' -draw 'roundrectangle 40,175 1336,705 12,12'",
                "-fill '#1E3A8A' -draw 'roundrectangle 40,175 1336,225 12,12'",
                f"-font {FONT_BOLD} -pointsize 16 -fill white -draw 'text 60,208 \"Split Table Feature: Dividing One Table at Any Row\"'",
                # Before split table
                "-fill '#F8FAFC' -draw 'roundrectangle 70,250 660,670 8,8'",
                f"-font {FONT_BOLD} -pointsize 15 -fill '#0F172A' -draw 'text 90,285 \"1. Before Split (Cursor on Row 4):\"'",
                "-fill '#0284C7' -draw 'rectangle 90,310 640,340'",
                f"-font {FONT_BOLD} -pointsize 12 -fill white -draw 'text 105,330 \"Item No | Component Name   | Category\"'",
                "-fill '#FFFFFF' -stroke '#CBD5E1' -draw 'rectangle 90,340 640,370'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#0F172A' -draw 'text 105,360 \"1       | Motherboard      | Hardware\"'",
                "-fill '#FFFFFF' -stroke '#CBD5E1' -draw 'rectangle 90,370 640,400'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#0F172A' -draw 'text 105,390 \"2       | Processor CPU    | Hardware\"'",
                "-fill '#FEF08A' -stroke '#EAB308' -draw 'rectangle 90,400 640,430' -stroke none",
                f"-font {FONT_BOLD} -pointsize 12 -fill '#854D0E' -draw 'text 105,420 \"3 ➔ Cursor position here (Press Ctrl+Shift+Enter)\"'",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#DC2626' -draw 'text 90,480 \"Shortcut: Ctrl + Shift + Enter\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#475569' -draw 'text 90,510 \"Or Layout tab > Merge group > Split Table button.\"'",
                # After split tables
                "-fill '#F8FAFC' -draw 'roundrectangle 700,250 1300,670 8,8'",
                f"-font {FONT_BOLD} -pointsize 15 -fill '#0F172A' -draw 'text 720,285 \"2. After Split (Two Distinct Independent Tables):\"'",
                # Table 1
                "-fill '#0284C7' -draw 'rectangle 720,310 1270,335'",
                f"-font {FONT_BOLD} -pointsize 11 -fill white -draw 'text 735,328 \"Item No | Component Name   | Category [Table 1]\"'",
                "-fill '#FFFFFF' -stroke '#CBD5E1' -draw 'rectangle 720,335 1270,360'",
                f"-font {FONT_REGULAR} -pointsize 11 -fill '#0F172A' -draw 'text 735,352 \"1       | Motherboard      | Hardware\"'",
                "-fill '#FFFFFF' -stroke '#CBD5E1' -draw 'rectangle 720,360 1270,385' -stroke none",
                f"-font {FONT_REGULAR} -pointsize 11 -fill '#0F172A' -draw 'text 735,377 \"2       | Processor CPU    | Hardware\"'",
                # Spacer paragraph
                f"-font {FONT_BOLD} -pointsize 12 -fill '#2563EB' -draw 'text 720,415 \"¶ [Blank editable paragraph line created between tables]\"'",
                # Table 2
                "-fill '#0D9488' -draw 'rectangle 720,435 1270,460'",
                f"-font {FONT_BOLD} -pointsize 11 -fill white -draw 'text 735,453 \"Item No | Component Name   | Category [Table 2]\"'",
                "-fill '#FFFFFF' -stroke '#CBD5E1' -draw 'rectangle 720,460 1270,485' -stroke none",
                f"-font {FONT_REGULAR} -pointsize 11 -fill '#0F172A' -draw 'text 735,477 \"3       | Antivirus Suite  | Software\"'",
                "-fill '#DCFCE7' -stroke '#16A34A' -draw 'roundrectangle 720,520 1270,640 6,6' -stroke none",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#15803D' -draw 'text 740,550 \"KEY COPA BENEFIT:\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#14532D' -draw 'text 740,580 \"• You can easily type text or insert headings between split tables.\" '",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#14532D' -draw 'text 740,605 \"• To re-join tables: Delete the blank paragraph mark (¶) between them.\" '"
            ],
            "Splitting a table into two independent tables at the cursor position using Ctrl+Shift+Enter or Split Table."
        ),
        # 10. Repeating header rows across pages
        (
            "ch9_t2_repeating_header_rows.jpg",
            "Repeat Header Rows Across Pages",
            "Table Tools > Layout > Data > Repeat Header Rows",
            "Layout",
            "Topic 9.2",
            [
                "-fill '#FFFFFF' -draw 'roundrectangle 40,175 720,705 12,12'",
                "-fill '#1E3A8A' -draw 'roundrectangle 40,175 720,225 12,12'",
                f"-font {FONT_BOLD} -pointsize 16 -fill white -draw 'text 60,208 \"Table Properties > Row Tab\"'",
                "-fill '#F8FAFC' -draw 'roundrectangle 60,250 700,530 8,8'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#0F172A' -draw 'text 80,285 \"Row Options for Long Tables:\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 100,330 \"[✓] Allow row to break across pages\"'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#0284C7' -draw 'text 100,380 \"[✓] Repeat as header row at the top of each page\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#64748B' -draw 'text 120,415 \"Automatically reprints the table column titles on Page 2, 3, etc.\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#64748B' -draw 'text 120,440 \"Header remains fully editable only on the first page.\"'",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#1E3A8A' -draw 'text 100,490 \"One-click Ribbon icon: Layout > Repeat Header Rows\"'",
                "-fill '#1E3A8A' -draw 'roundrectangle 460,630 560,670 6,6'",
                f"-font {FONT_BOLD} -pointsize 13 -fill white -draw 'text 495,655 \"OK\"'",
                # Right multi-page preview
                "-fill '#FFFFFF' -draw 'roundrectangle 745,175 1336,705 12,12'",
                "-fill '#0284C7' -draw 'roundrectangle 745,175 1336,225 12,12'",
                f"-font {FONT_BOLD} -pointsize 16 -fill white -draw 'text 765,208 \"Multi-Page Document Preview\"'",
                # Page 1 preview
                "-fill '#F1F5F9' -draw 'rectangle 765,260 1020,480'",
                f"-font {FONT_BOLD} -pointsize 12 -fill '#0F172A' -draw 'text 860,285 \"[PAGE 1]\"'",
                "-fill '#0284C7' -draw 'rectangle 775,300 1010,320'",
                f"-font {FONT_BOLD} -pointsize 9 -fill white -draw 'text 785,314 \"Roll | Student Name | Score\"'",
                "-fill '#FFFFFF' -draw 'rectangle 775,320 1010,470'",
                f"-font {FONT_REGULAR} -pointsize 9 -fill '#475569' -draw 'text 785,340 \"101 | Ananya Rao    | 92%\"'",
                f"-font {FONT_REGULAR} -pointsize 9 -fill '#475569' -draw 'text 785,360 \"102 | Bharat Joshi  | 89%\"'",
                # Page 2 preview with auto repeated header
                "-fill '#F1F5F9' -draw 'rectangle 1045,260 1300,480'",
                f"-font {FONT_BOLD} -pointsize 12 -fill '#0F172A' -draw 'text 1140,285 \"[PAGE 2]\"'",
                "-fill '#0284C7' -draw 'rectangle 1055,300 1290,320'",
                f"-font {FONT_BOLD} -pointsize 9 -fill white -draw 'text 1065,314 \"Roll | Student Name | Score ★\"'",
                "-fill '#FFFFFF' -draw 'rectangle 1055,320 1290,470'",
                f"-font {FONT_REGULAR} -pointsize 9 -fill '#475569' -draw 'text 1065,340 \"135 | Sneha Sen     | 95%\"'",
                f"-font {FONT_REGULAR} -pointsize 9 -fill '#475569' -draw 'text 1065,360 \"136 | Varun Mehta   | 87%\"'",
                "-fill '#FEF3C7' -stroke '#F59E0B' -draw 'roundrectangle 765,510 1300,670 6,6' -stroke none",
                f"-font {FONT_BOLD} -pointsize 12 -fill '#B45309' -draw 'text 785,540 \"COPA EXAM WARNING:\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#78350F' -draw 'text 785,570 \"• Do NOT manually re-type table headers on page 2.\" '",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#78350F' -draw 'text 785,600 \"• If new rows are inserted on page 1, manually typed headers shift down.\" '",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#78350F' -draw 'text 785,630 \"• Repeat Header Rows dynamically re-anchors to page boundaries.\" '"
            ],
            "Repeat Header Rows feature reprinting table headers automatically on every subsequent page."
        ),
        # 11. Numbered and bulleted lists
        (
            "ch9_t3_bulleted_numbered_lists.jpg",
            "Bulleted & Numbered Lists",
            "Home > Paragraph > Bullets / Numbering Dropdown Galleries",
            "Home",
            "Topic 9.3",
            [
                "-fill '#FFFFFF' -draw 'roundrectangle 40,175 720,705 12,12'",
                "-fill '#1E3A8A' -draw 'roundrectangle 40,175 720,225 12,12'",
                f"-font {FONT_BOLD} -pointsize 16 -fill white -draw 'text 60,208 \"1. Bullet Library Gallery\"'",
                "-fill '#F8FAFC' -draw 'roundrectangle 60,250 700,680 8,8'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#0F172A' -draw 'text 80,285 \"Standard Bullet Characters:\"'",
                f"-font {FONT_BOLD} -pointsize 16 -fill '#0284C7' -draw 'text 100,330 \"• Solid Round Dot (Default bullet)\"'",
                f"-font {FONT_BOLD} -pointsize 16 -fill '#0284C7' -draw 'text 100,375 \"○ Hollow Circle (Secondary sub-level)\"'",
                f"-font {FONT_BOLD} -pointsize 16 -fill '#0284C7' -draw 'text 100,420 \"■ Solid Square (Technical lists)\"'",
                f"-font {FONT_BOLD} -pointsize 16 -fill '#0284C7' -draw 'text 100,465 \"❖ Diamond / Star bullet\"'",
                f"-font {FONT_BOLD} -pointsize 16 -fill '#059669' -draw 'text 100,510 \"✔ Checkmark / Tick (Tasks & checklists)\"'",
                f"-font {FONT_BOLD} -pointsize 16 -fill '#0284C7' -draw 'text 100,555 \"➔ Arrow bullet (Processes & steps)\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#475569' -draw 'text 80,620 \"Access: Home tab > Paragraph group > Bullets icon (Ctrl+Shift+L)\"'",
                # Right panel
                "-fill '#FFFFFF' -draw 'roundrectangle 745,175 1336,705 12,12'",
                "-fill '#0284C7' -draw 'roundrectangle 745,175 1336,225 12,12'",
                f"-font {FONT_BOLD} -pointsize 16 -fill white -draw 'text 765,208 \"2. Numbering Library Gallery\"'",
                "-fill '#F8FAFC' -draw 'roundrectangle 765,250 1315,680 8,8'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#0F172A' -draw 'text 785,285 \"Standard Numbering Formats:\"'",
                f"-font {FONT_BOLD} -pointsize 15 -fill '#0F172A' -draw 'text 810,330 \"1.  2.  3.      (Standard Arabic numbers with period)\"'",
                f"-font {FONT_BOLD} -pointsize 15 -fill '#0F172A' -draw 'text 810,375 \"1)  2)  3)      (Numbers with closing parenthesis)\"'",
                f"-font {FONT_BOLD} -pointsize 15 -fill '#0F172A' -draw 'text 810,420 \"I.  II.  III.   (Uppercase Roman numerals)\"'",
                f"-font {FONT_BOLD} -pointsize 15 -fill '#0F172A' -draw 'text 810,465 \"i.  ii.  iii.   (Lowercase Roman numerals)\"'",
                f"-font {FONT_BOLD} -pointsize 15 -fill '#0F172A' -draw 'text 810,510 \"A.  B.  C.      (Uppercase letters)\"'",
                f"-font {FONT_BOLD} -pointsize 15 -fill '#0F172A' -draw 'text 810,555 \"a)  b)  c)      (Lowercase letters with parenthesis)\"'",
                "-fill '#FEF3C7' -stroke '#F59E0B' -draw 'roundrectangle 785,600 1295,665 6,6' -stroke none",
                f"-font {FONT_BOLD} -pointsize 12 -fill '#B45309' -draw 'text 805,625 \"TIP: Bullet lists show unordered items; Number lists show sequential order.\"'",
                f"-font {FONT_REGULAR} -pointsize 11 -fill '#78350F' -draw 'text 805,648 \"Pressing Enter twice at the end of a list automatically exits list mode.\"' "
            ],
            "Galleries of standard bullet shapes and alphanumeric numbering formats in Microsoft Word."
        ),
        # 12. Change bullet characters and number formats
        (
            "ch9_t3_change_bullet_number_format.jpg",
            "Change Bullets & Number Formats",
            "Home > Paragraph > Dropdown > Change List Style",
            "Home",
            "Topic 9.3",
            [
                "-fill '#FFFFFF' -draw 'roundrectangle 40,175 1336,705 12,12'",
                "-fill '#1E3A8A' -draw 'roundrectangle 40,175 1336,225 12,12'",
                f"-font {FONT_BOLD} -pointsize 16 -fill white -draw 'text 60,208 \"Switching List Formats for Existing Paragraphs\"'",
                # Step 1: Bullet list
                "-fill '#F8FAFC' -draw 'roundrectangle 60,250 670,470 8,8'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#0F172A' -draw 'text 80,285 \"Before: Standard Bullet List:\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 100,320 \"• Connect power supply cable securely.\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 100,355 \"• Attach HDMI / VGA monitor cable.\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 100,390 \"• Connect USB keyboard and optical mouse.\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 100,425 \"• Turn ON the main UPS power switch.\"'",
                # Step 2: Numbered list
                "-fill '#F8FAFC' -draw 'roundrectangle 705,250 1315,470 8,8'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#059669' -draw 'text 725,285 \"After: Converted to Sequential Numbered Steps:\"'",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#0F172A' -draw 'text 745,320 \"Step 1) Connect power supply cable securely.\"'",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#0F172A' -draw 'text 745,355 \"Step 2) Attach HDMI / VGA monitor cable.\"'",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#0F172A' -draw 'text 745,390 \"Step 3) Connect USB keyboard and optical mouse.\"'",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#0F172A' -draw 'text 745,425 \"Step 4) Turn ON the main UPS power switch.\"'",
                # Instructions
                "-fill '#EFF6FF' -draw 'roundrectangle 60,490 1315,675 8,8'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#1E40AF' -draw 'text 80,525 \"HOW TO CHANGE FORMATS INSTANTLY:\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#1E3A8A' -draw 'text 80,560 \"1. Select the existing list paragraphs (drag mouse or Shift + Up/Down).\" '",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#1E3A8A' -draw 'text 80,590 \"2. Click the Numbering dropdown icon on the Home tab ribbon.\" '",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#1E3A8A' -draw 'text 80,620 \"3. Hover over different styles to see Live Preview directly in your document.\" '",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#1E3A8A' -draw 'text 80,650 \"4. Click the desired format (e.g. A, B, C or 1), 2), 3)) to apply immediately without retyping.\" '"
            ],
            "Dynamically converting bulleted paragraphs into sequential numbered steps with live formatting."
        ),
        # 13. Define custom bullets
        (
            "ch9_t3_define_custom_bullets.jpg",
            "Define Custom Bullets",
            "Home > Paragraph > Bullets > Define New Bullet...",
            "Home",
            "Topic 9.3",
            [
                "-fill '#FFFFFF' -draw 'roundrectangle 40,175 720,705 12,12'",
                "-fill '#1E3A8A' -draw 'roundrectangle 40,175 720,225 12,12'",
                f"-font {FONT_BOLD} -pointsize 16 -fill white -draw 'text 60,208 \"Define New Bullet Dialog Box\"'",
                "-fill '#F8FAFC' -draw 'roundrectangle 60,250 700,520 8,8'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#0F172A' -draw 'text 80,285 \"Bullet character source options:\"'",
                "-fill '#0284C7' -draw 'roundrectangle 100,320 230,365 6,6'",
                f"-font {FONT_BOLD} -pointsize 13 -fill white -draw 'text 125,348 \"[ Symbol... ]\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#334155' -draw 'text 250,348 \"Pick from Wingdings, Webdings, or Unicode.\"'",
                "-fill '#0284C7' -draw 'roundrectangle 100,385 230,430 6,6'",
                f"-font {FONT_BOLD} -pointsize 13 -fill white -draw 'text 125,413 \"[ Picture... ]\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#334155' -draw 'text 250,413 \"Import company logo or custom mini image.\"'",
                "-fill '#0284C7' -draw 'roundrectangle 100,450 230,495 6,6'",
                f"-font {FONT_BOLD} -pointsize 13 -fill white -draw 'text 135,478 \"[ Font... ]\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#334155' -draw 'text 250,478 \"Change bullet color, size & underline.\"'",
                "-fill '#1E3A8A' -draw 'roundrectangle 460,630 560,670 6,6'",
                f"-font {FONT_BOLD} -pointsize 13 -fill white -draw 'text 495,655 \"OK\"'",
                # Right panel: Character preview
                "-fill '#FFFFFF' -draw 'roundrectangle 745,175 1336,705 12,12'",
                "-fill '#0284C7' -draw 'roundrectangle 745,175 1336,225 12,12'",
                f"-font {FONT_BOLD} -pointsize 16 -fill white -draw 'text 765,208 \"Custom Symbol Gallery (Wingdings)\"'",
                "-fill '#F8FAFC' -draw 'roundrectangle 765,250 1315,670 8,8'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#0F172A' -draw 'text 785,285 \"Popular COPA Symbol Codes:\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#1E3A8A' -draw 'text 810,325 \"Character 252 (Wingdings): ✔  Checkmark / Tick\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#1E3A8A' -draw 'text 810,365 \"Character 232 (Wingdings): ➔  Right arrow pointer\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#1E3A8A' -draw 'text 810,405 \"Character 118 (Wingdings): ❖  Decorative star\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#1E3A8A' -draw 'text 810,445 \"Character 42  (Wingdings): ☎  Telephone icon\"'",
                "-fill '#DCFCE7' -stroke '#16A34A' -draw 'roundrectangle 785,490 1295,640 6,6' -stroke none",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#15803D' -draw 'text 805,520 \"BENEFITS OF CUSTOM BULLETS:\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#14532D' -draw 'text 805,550 \"• Allows applying brand colors to bullet symbols using Font button.\" '",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#14532D' -draw 'text 805,580 \"• Newly defined bullets appear under 'Document Bullets' for quick reuse.\" '",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#14532D' -draw 'text 805,610 \"• Custom graphic bullets enhance student resumes and brochures.\" '"
            ],
            "Define New Bullet dialog using Symbol, Picture, and Font dialogs for custom bullet icons."
        ),
        # 14. Multilevel lists and indentation
        (
            "ch9_t3_multilevel_indentation.jpg",
            "Multilevel Lists & Indentation",
            "Home > Paragraph > Multilevel List / Increase & Decrease Indent",
            "Home",
            "Topic 9.3",
            [
                "-fill '#FFFFFF' -draw 'roundrectangle 40,175 720,705 12,12'",
                "-fill '#1E3A8A' -draw 'roundrectangle 40,175 720,225 12,12'",
                f"-font {FONT_BOLD} -pointsize 16 -fill white -draw 'text 60,208 \"Multilevel List Hierarchy (Up to 9 Levels)\"'",
                "-fill '#F8FAFC' -draw 'roundrectangle 60,250 700,680 8,8'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#0F172A' -draw 'text 80,285 \"Document Outline Structure:\"'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#0284C7' -draw 'text 90,325 \"1. Hardware Components  [Level 1]\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 120,360 \"1.1. Input Devices  [Level 2 - Press Tab]\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#64748B' -draw 'text 150,395 \"1.1.1. Keyboard  [Level 3 - Press Tab again]\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#64748B' -draw 'text 150,425 \"1.1.2. Optical Mouse\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 120,460 \"1.2. Output Devices\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#64748B' -draw 'text 150,495 \"1.2.1. LED Monitor\"'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#0284C7' -draw 'text 90,535 \"2. Software Components  [Level 1 - Press Shift+Tab]\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 120,570 \"2.1. System Software (Windows 11, Ubuntu Linux)\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 120,605 \"2.2. Application Software (MS Word, Excel, Tally)\"'",
                # Right panel
                "-fill '#FFFFFF' -draw 'roundrectangle 745,175 1336,705 12,12'",
                "-fill '#0284C7' -draw 'roundrectangle 745,175 1336,225 12,12'",
                f"-font {FONT_BOLD} -pointsize 16 -fill white -draw 'text 765,208 \"Indentation Controls & Keyboard Shortcuts\"'",
                "-fill '#F8FAFC' -draw 'roundrectangle 765,250 1315,670 8,8'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#0F172A' -draw 'text 785,285 \"Navigation & Level Demotion Keys:\"'",
                "-fill '#E2E8F0' -draw 'roundrectangle 785,320 920,360 6,6'",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#0F172A' -draw 'text 820,345 \"Tab Key\"'",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#0284C7' -draw 'text 940,345 \"Increase Indent / Demote level (1 ➔ 1.1)\"'",
                "-fill '#E2E8F0' -draw 'roundrectangle 785,380 920,420 6,6'",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#0F172A' -draw 'text 795,405 \"Shift + Tab\"'",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#0284C7' -draw 'text 940,405 \"Decrease Indent / Promote level (1.1 ➔ 1)\"'",
                "-fill '#FEF3C7' -stroke '#F59E0B' -draw 'roundrectangle 785,450 1295,640 6,6' -stroke none",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#B45309' -draw 'text 805,480 \"CHANGE LIST LEVEL MENU:\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#78350F' -draw 'text 805,510 \"• Click Multilevel List icon > Change List Level to jump to any level 1-9.\" '",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#78350F' -draw 'text 805,540 \"• Links seamlessly to Word Headings (Heading 1, Heading 2).\" '",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#78350F' -draw 'text 805,570 \"• Automatic legal numbering (1.1.1, 1.1.2) updates instantly if items move.\" '",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#78350F' -draw 'text 805,600 \"• Standard for government tenders and technical manuals.\" '"
            ],
            "Multilevel lists showing nested hierarchical outlines (1., 1.1, 1.1.1) and Tab/Shift+Tab indent controls."
        ),
        # 15. Restart and continue list numbering
        (
            "ch9_t3_restart_continue_numbering.jpg",
            "Restart & Continue List Numbering",
            "Right-Click List Number > Restart at 1 / Continue Numbering",
            "Home",
            "Topic 9.3",
            [
                "-fill '#FFFFFF' -draw 'roundrectangle 40,175 1336,705 12,12'",
                "-fill '#1E3A8A' -draw 'roundrectangle 40,175 1336,225 12,12'",
                f"-font {FONT_BOLD} -pointsize 16 -fill white -draw 'text 60,208 \"Managing Sequence Across Broken Document Sections\"'",
                # Option 1: Restart at 1
                "-fill '#F8FAFC' -draw 'roundrectangle 60,250 670,480 8,8'",
                f"-font {FONT_BOLD} -pointsize 15 -fill '#0F172A' -draw 'text 80,285 \"Scenario A: Restart at 1 (New Experiment/Exercise)\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 100,320 \"Exercise 1 (Morning Batch):\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#64748B' -draw 'text 120,350 \"1. Format hard drive partitions.\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#64748B' -draw 'text 120,380 \"2. Install Windows OS.\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 100,420 \"Exercise 2 (Afternoon Batch - Restarted):\"'",
                f"-font {FONT_BOLD} -pointsize 12 -fill '#DC2626' -draw 'text 120,450 \"1. [Restarted at 1] Configure IP addresses.\"'",
                # Option 2: Continue Numbering
                "-fill '#F8FAFC' -draw 'roundrectangle 705,250 1315,480 8,8'",
                f"-font {FONT_BOLD} -pointsize 15 -fill '#0F172A' -draw 'text 725,285 \"Scenario B: Continue Numbering (Interrupted List)\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 745,320 \"Part 1: Initial Steps:\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#64748B' -draw 'text 765,350 \"1. Inspect motherboard RAM slots.\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#64748B' -draw 'text 765,380 \"2. Insert DDR4 RAM module.\"'",
                f"-font {FONT_ITALIC} -pointsize 12 -fill '#0284C7' -draw 'text 745,415 \"[Note: Ensure anti-static wrist strap is worn]\"'",
                f"-font {FONT_BOLD} -pointsize 12 -fill '#059669' -draw 'text 765,450 \"3. [Continued from 2] Lock the retaining clips securely.\"'",
                # Right click menu
                "-fill '#EFF6FF' -draw 'roundrectangle 60,505 1315,675 8,8'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#1E40AF' -draw 'text 80,535 \"HOW TO ACCESS CONTEXT CONTROLS:\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#1E3A8A' -draw 'text 80,570 \"1. Right-click directly onto any number or letter in the list.\" '",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#1E3A8A' -draw 'text 80,600 \"2. Choose 'Restart at 1' to reset numbering counter back to the beginning.\" '",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#1E3A8A' -draw 'text 80,630 \"3. Choose 'Continue Numbering' to link sequence back to the preceding list above.\" '"
            ],
            "Right-click context menu options to Restart at 1 or Continue Numbering across document paragraphs."
        ),
        # 16. Set starting number values
        (
            "ch9_t3_set_starting_number_value.jpg",
            "Set Starting Number Value",
            "Right-Click List Number > Set Numbering Value...",
            "Home",
            "Topic 9.3",
            [
                "-fill '#FFFFFF' -draw 'roundrectangle 40,175 720,705 12,12'",
                "-fill '#1E3A8A' -draw 'roundrectangle 40,175 720,225 12,12'",
                f"-font {FONT_BOLD} -pointsize 16 -fill white -draw 'text 60,208 \"Set Numbering Value Dialog Box\"'",
                "-fill '#F8FAFC' -draw 'roundrectangle 60,250 700,520 8,8'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#0F172A' -draw 'text 80,285 \"Numbering start options:\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 100,325 \"(•) Start new list\"'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#0284C7' -draw 'text 100,370 \"Set value to:   [  50  ▲▼ ]\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#64748B' -draw 'text 120,405 \"List begins directly at step 50 instead of 1.\"'",
                f"-font {FONT_REGULAR} -pointsize 13 -fill '#334155' -draw 'text 100,450 \"( ) Continue from previous list\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#64748B' -draw 'text 120,480 \"[ ] Advance value (skip numbers)\"'",
                "-fill '#1E3A8A' -draw 'roundrectangle 460,630 560,670 6,6'",
                f"-font {FONT_BOLD} -pointsize 13 -fill white -draw 'text 495,655 \"OK\"'",
                # Right panel
                "-fill '#FFFFFF' -draw 'roundrectangle 745,175 1336,705 12,12'",
                "-fill '#0284C7' -draw 'roundrectangle 745,175 1336,225 12,12'",
                f"-font {FONT_BOLD} -pointsize 16 -fill white -draw 'text 765,208 \"Practical Application in Question Papers\"'",
                "-fill '#F8FAFC' -draw 'roundrectangle 765,250 1315,670 8,8'",
                f"-font {FONT_BOLD} -pointsize 14 -fill '#0F172A' -draw 'text 785,285 \"Exam Question Paper Part B (Starts at Q50):\"'",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#0F172A' -draw 'text 810,330 \"50. Which memory type requires periodic electrical refresh?\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#475569' -draw 'text 840,360 \"a) SRAM       b) DRAM       c) ROM       d) Flash\"'",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#0F172A' -draw 'text 810,405 \"51. What is the clock speed measurement unit for modern CPUs?\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#475569' -draw 'text 840,435 \"a) Kilohertz   b) Megabyte   c) Gigahertz  d) Nanosecond\"'",
                "-fill '#DCFCE7' -stroke '#16A34A' -draw 'roundrectangle 785,490 1295,640 6,6' -stroke none",
                f"-font {FONT_BOLD} -pointsize 13 -fill '#15803D' -draw 'text 805,520 \"USEFUL IN MULTI-SECTION PAPERS:\"'",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#14532D' -draw 'text 805,550 \"• Avoids typing numbers by hand which ruins hanging indentation.\" '",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#14532D' -draw 'text 805,580 \"• Keeps automatic renumbering active if new questions are inserted.\" '",
                f"-font {FONT_REGULAR} -pointsize 12 -fill '#14532D' -draw 'text 805,610 \"• Available by right clicking number > Set Numbering Value.\" '"
            ],
            "Set Numbering Value dialog box allowing custom starting values (e.g. starting list at 50)."
        )
    ]

    for fname, title, sub, tab, badge, content, caption in images:
        out_path = os.path.join(OUT_DIR, fname)
        cmd = base_cmd()
        add_header(cmd, title, sub, tab, badge)
        cmd.extend(content)
        add_footer(cmd, caption)
        cmd.append(out_path)
        full_cmd = " ".join(cmd)
        subprocess.run(full_cmd, shell=True, check=True)
        print(f"Generated: {fname}")

if __name__ == "__main__":
    generate_ch9_images()
EOF
python3 /tmp/generate_ch9_images.py
