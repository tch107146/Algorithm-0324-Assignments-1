# Algorithm Assignment 1: Linked List Operations

## 👤 學生資訊 (Student Information)
* **學校科系**：國立澎湖科技大學 資訊工程系 (NPU CSIE)
* **學號**：1113405013
* **姓名**：蔡晟旭 (Cheng-Hsu, Tsai)
* **日期**：2026/04/04

---

## 📝 專案簡介 (Description)
本專案為「演算法」課程之作業一。主要使用 Java 程式語言實作**單向鏈結串列 (Singly Linked List)** 的核心資料結構，並以靜態方法 (Static Methods) 傳遞 `head` 節點來進行操作。除了程式實作外，亦探討各項操作在記憶體模型中的時間複雜度 (Time Complexity)。

## 📁 檔案結構 (File Structure)
* `Algorithm_0324_Assignments_1.java`：Java 主程式碼，包含 Node 結構定義與四大核心操作方法。
* `screenshot.png`：終端機執行結果之截圖，用於證明程式碼邏輯正確。
* `report.tex` / `report.pdf`：使用 IEEE 格式撰寫的英文 XeLaTeX 報告，包含詳細的實作細節與複雜度分析。

---

## 🚀 核心功能與時間複雜度 (Features & Time Complexity)
基於無專屬 Tail 指標的單向鏈結串列架構，本程式實作了以下功能：

1. **Insert at Head (頭部插入)**
   * **複雜度**：O(1)
   * **說明**：只需建立新節點並將指標指向原來的 head，無須走訪整個串列，效率最高。
2. **Insert at Tail (尾部插入)**
   * **複雜度**：O(n)
   * **說明**：必須從 head 開始逐一走訪至最後一個節點 (next 為 null) 才能進行插入。
3. **Delete by Key (刪除特定節點)**
   * **複雜度**：O(n)
   * **說明**：需循序走訪尋找目標節點及其前一個節點，將指標跳過目標節點以完成刪除。最壞情況下需走訪完整個串列。
4. **Search (搜尋特定數值)**
   * **複雜度**：O(n)
   * **說明**：由於 Linked List 不支援隨機存取 (Random Access)，必須循序比對數值。

---

## 💻 如何執行 (How to Run)
請確保您的執行環境已安裝 JDK (Java Development Kit)。

1. 開啟終端機 (Terminal) 或命令提示字元 (CMD)。
2. 切換至此專案所在的目錄。
3. 輸入以下指令進行編譯：
   ```bash
   javac Algorithm_0324_Assignments_1.java
   ```
4. 編譯成功後，輸入以下指令執行程式：
   ```bash
   java Algorithm_0324_Assignments_1
   ```

### 預期執行輸出
```text
=== Assignment 1: Linked List Operations Test ===
Inserted 30 at the head.
Inserted 20 at the head.
Inserted 10 at the head.
Current Linked List: 10 -> 20 -> 30 -> null
-------------------------
Inserted 40 at the tail.
Current Linked List: 10 -> 20 -> 30 -> 40 -> null
-------------------------
Deleted 20 from the list.
Current Linked List: 10 -> 30 -> 40 -> null
-------------------------
Search for 30: Found
```