<!DOCTYPE html>
<html lang="ar" dir="rtl">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no">
<title>المحاسب الذكي</title>
<script src="https://cdn.jsdelivr.net/npm/tesseract.js@5.1.1/dist/tesseract.min.js"></script>

<style>
*{box-sizing:border-box;-webkit-tap-highlight-color:transparent}
body{margin:0;font-family:Tahoma,Arial,sans-serif;background:#f1f4f8;color:#172b40}
header{background:#153650;color:#fff;padding:19px;text-align:center}
header h2{margin:0}header p{font-size:12px;color:#b9d1e3;margin:7px 0 0}
.container{padding:14px;max-width:760px;margin:auto}
.cards{display:grid;grid-template-columns:repeat(2,1fr);gap:10px}
.card,.section{background:#fff;border-radius:12px;padding:15px;box-shadow:0 2px 8px #0000000b}
.card small{color:#718096}.card h3{margin:9px 0 0;font-size:19px}
.green{color:#159765}.red{color:#dc4545}.blue{color:#2878bb}
.nav{display:grid;grid-template-columns:repeat(3,1fr);gap:5px;margin:15px 0}
.nav button{background:#dce8f1;color:#174566;font-weight:bold;padding:10px 3px;font-size:12px}
.nav button.active{background:#17618e;color:#fff}
button{border:0;border-radius:8px;padding:12px;font-size:14px;cursor:pointer}
.primary{background:#17618e;color:#fff;width:100%;margin-top:7px}
.secondary{background:#e6eef5;color:#194d70}
.danger{background:#ffe8e8;color:#c33}
input,select,textarea{width:100%;padding:12px;margin:6px 0;border:1px solid #d8e0e8;border-radius:8px;font-size:15px;background:#fff;color:#172b40}
label{font-size:13px;color:#536779}
.page{display:none}.page.active{display:block}
.chatbox{height:370px;overflow-y:auto;background:#f4f7fa;border-radius:10px;padding:10px}
.message{padding:11px;border-radius:12px;margin:8px 0;max-width:92%;white-space:pre-wrap;line-height:1.7;font-size:14px;overflow-wrap:anywhere}
.bot{background:#fff;margin-left:auto}.user{background:#17618e;color:#fff;margin-right:auto}
.message img{display:block;max-width:100%;max-height:210px;object-fit:contain;border-radius:8px;margin-top:8px;background:#eee}
.chatinput{display:flex;gap:6px;align-items:center;margin-top:8px}
.chatinput input{flex:1;min-width:0}.chatinput button{background:#17618e;color:#fff}
.attach{background:#e6eef5!important;color:#194d70!important;font-size:21px;padding:9px 13px!important}
.preview{display:none;background:#fff;border:1px solid #dce5ec;border-radius:10px;padding:8px;margin-top:8px}
.preview img{max-width:100%;max-height:180px;display:block;margin:auto;border-radius:7px}
.preview button{margin-top:7px}
.hint{font-size:12px;color:#778899;line-height:1.7}
.person{padding:13px;border:1px solid #e3e9ef;border-radius:9px;margin:8px 0;background:#fff}
.transaction{border-bottom:1px solid #eee;padding:12px 0;line-height:1.8}
.transaction img{width:100%;max-height:230px;object-fit:contain;margin-top:8px;border-radius:8px;background:#eee}
.hidden{display:none!important}
.tag{display:inline-block;padding:3px 8px;border-radius:20px;background:#eaf1f6;font-size:11px;margin:3px}
.draft{border:1px solid #e0e8ef;border-radius:10px;padding:12px;margin-top:10px;background:#fff}
.draft strong{color:#174d70}
.wallet-summary{display:grid;grid-template-columns:repeat(2,1fr);gap:9px;margin:12px 0}
.wallet-box{background:#f2f6fa;padding:12px;border-radius:9px}
.wallet-box small{color:#718096}
.wallet-box h3{margin:8px 0 0;font-size:18px}
.wallet-movement{padding:12px 4px;border-bottom:1px solid #e8edf2;line-height:1.8}
.wallet-movement:last-child{border-bottom:0}
.report-grid{display:grid;grid-template-columns:repeat(2,1fr);gap:9px;margin:12px 0}
.report-box{background:#f2f6fa;padding:12px;border-radius:9px;min-width:0}
.report-box small{color:#718096}
.report-box h3{margin:8px 0 0;font-size:17px;overflow-wrap:anywhere}
.report-category{display:flex;justify-content:space-between;gap:10px;padding:10px 4px;border-bottom:1px solid #e8edf2}
@media(max-width:360px){
.chatinput button{padding:10px 8px}
.cards{gap:7px}.card{padding:12px 8px}
.nav button{font-size:10px;padding:9px 2px}
}
#appShell{display:none}
#loginScreen{min-height:100vh;display:flex;align-items:center;justify-content:center;padding:22px;background:linear-gradient(145deg,#102d43,#1b648b)}
.login-card{width:100%;max-width:390px;background:#fff;border-radius:18px;padding:24px;box-shadow:0 12px 40px #0003}
.login-card h2{margin:0 0 8px;color:#173e58}
.login-card p{color:#718096;font-size:13px;line-height:1.7}
.login-card button{width:100%;margin-top:8px;background:#17618e;color:#fff}
.login-error{color:#c33!important;min-height:20px}
.lock-btn{float:left;background:#e6eef5;color:#194d70;padding:8px 11px;font-size:12px}
.security-note{font-size:11px!important;background:#fff8e7;padding:9px;border-radius:8px;color:#795b19!important}
</style>
</head>

<body>

<div id="loginScreen">
  <div class="login-card">
    <h2>💰 المحاسب الذكي</h2>
    <p id="loginIntro">أهلاً بك. أنشئ بيانات الدخول لأول مرة.</p>

    <div id="setupFields">
      <label>اسم صاحب الحساب</label>
      <input id="ownerName" autocomplete="name" placeholder="اكتب اسمك">

      <label>رقم سري من 4 إلى 8 أرقام</label>
      <input id="newPin" type="password" inputmode="numeric" maxlength="8" placeholder="••••">

      <label>تأكيد الرقم السري</label>
      <input id="confirmPin" type="password" inputmode="numeric" maxlength="8" placeholder="أعد كتابة الرقم السري">

      <button onclick="createAccount()">إنشاء الحساب</button>
    </div>

    <div id="unlockFields" class="hidden">
      <label>الرقم السري</label>
      <input id="loginPin" type="password" inputmode="numeric" maxlength="8" placeholder="أدخل الرقم السري">
      <button onclick="unlockAccount()">دخول</button>
    </div>

    <p id="loginError" class="login-error"></p>

    <p class="security-note">
      تنبيه: هذه نسخة تجريبية محلية. بيانات الحساب نفسها ليست مشفرة بالكامل بعد.
    </p>
  </div>
</div>

<div id="appShell">

<header>
  <button class="lock-btn" onclick="lockApp()">قفل 🔒</button>
  <h2>💰 المحاسب الذكي</h2>
  <p id="welcomeLine">إدارة الحسابات والمعاملات والإيصالات</p>
</header>

<div class="container">

  <div class="cards">
    <div class="card"><small>مستحقاتك عند الناس</small><h3 class="green" id="totalOwed">0 ج</h3></div>
    <div class="card"><small>المبالغ التي عليك</small><h3 class="red" id="totalDebt">0 ج</h3></div>
    <div class="card"><small>إجمالي المبيعات</small><h3 class="blue" id="totalSales">0 ج</h3></div>
    <div class="card"><small>رصيد الخزنة</small><h3 class="green" id="cashBalance">0 ج</h3></div>
    <div class="card"><small>إجمالي المصروفات</small><h3 class="red" id="totalExpenses">0 ج</h3></div>
    <div class="card"><small>عدد الأشخاص</small><h3 id="totalPeople">0</h3></div>
  </div>

  <div class="nav">
    <button class="active" onclick="showPage('chat',this)">المحاسب</button>
    <button onclick="showPage('people',this)">الأشخاص</button>
    <button onclick="showPage('add',this)">معاملة</button>
    <button onclick="showPage('wallet',this)">الخزنة</button>
    <button onclick="showPage('expenses',this)">المصروفات</button>
    <button onclick="showPage('reports',this)">التقارير</button>
    <button onclick="showPage('alerts',this)">التنبيهات والنسخ الاحتياطي</button>
  </div>

  <!-- المحادثة -->
  <section id="chat" class="page active">
    <div class="section">
      <div style="display:flex;justify-content:space-between;align-items:center;gap:8px;flex-wrap:wrap">
        <h3 style="margin:0">🤖 المحادثة مع المحاسب</h3>
        <button class="secondary" style="padding:8px 10px;font-size:12px" onclick="clearChatHistory()">مسح المحادثة</button>
      </div>
      <div id="aiModelStatus" class="hint" style="background:#edf5fa;border-radius:8px;padding:9px;margin:10px 0;color:#245674">🤖 جاري تجهيز المساعد الذكي عند توفر الإنترنت لأول مرة...</div>
      <div class="chatbox" id="chatbox"></div>

      <div class="preview" id="attachmentPreview">
        <div class="hint">المرفق جاهز للإرسال:</div>
        <img id="previewImage" alt="معاينة الإيصال">
        <button class="primary" id="readReceiptBtn" onclick="readReceiptImage()">قراءة بيانات الإيصال</button>
        <p class="hint" id="ocrStatus"></p>
        <button class="danger" onclick="clearAttachment()">إزالة المرفق</button>
      </div>

      <div class="chatinput">
        <button class="attach" onclick="document.getElementById('chatFile').click()">📎</button>
        <input id="chatInput" placeholder="اكتب اللي حصل بطريقتك...">
        <button onclick="sendMessage()">إرسال</button>
      </div>

      <input id="chatFile" class="hidden" type="file" accept="image/*" onchange="selectChatAttachment(event)">

      <p class="hint">
        أمثلة:<br>
        «محمد خد بضاعة بـ5000 ودفع 2000»<br>
        «اشتريت من علي بضاعة بـ3000 ودفعت 1000»<br>
        «حساب محمد» أو «إجمالي الحسابات»
      </p>
    </div>
  </section>

  <!-- الأشخاص -->
  <section id="people" class="page">
    <div class="section">
      <h3>👥 الأشخاص المسجلون</h3>
      <input id="searchPeople" placeholder="ابحث عن شخص..." oninput="renderPeople()">
      <div id="peopleList"></div>
    </div>
  </section>

  <!-- معاملة جديدة -->
  <section id="add" class="page">
    <div class="section">
      <h3>📝 تسجيل معاملة جديدة</h3>

      <label>اسم الشخص</label>
      <input id="personName" placeholder="اسم الشخص">

      <label>نوع المعاملة</label>
      <select id="type">
        <option value="sale">بعت له (مستحقاتك عنده)</option>
        <option value="purchase">اشتريت منه (مبالغ عليك)</option>
        <option value="receive">استلمت منه دفعة</option>
        <option value="pay">دفعت له دفعة</option>
      </select>

      <label>المبلغ بالجنيه</label>
      <input id="amount" type="number" min="0.01" step="0.01" placeholder="المبلغ">

      <label>التاريخ</label>
      <input id="date" type="date">

      <label>تفاصيل المعاملة</label>
      <textarea id="details" placeholder="تفاصيل إضافية..."></textarea>

      <label>صورة الإيصال (اختياري)</label>
      <input id="receipt" type="file" accept="image/*">

      <button class="primary" onclick="saveTransaction()">حفظ المعاملة</button>
    </div>
  </section>

  <!-- الخزنة -->
  <section id="wallet" class="page">
    <div class="section">
      <h3>💰 الخزنة الرئيسية</h3>

      <div class="wallet-summary">
        <div class="wallet-box"><small>الرصيد الحالي</small><h3 class="green" id="walletCurrent">0 ج</h3></div>
        <div class="wallet-box"><small>إجمالي المقبوضات</small><h3 class="green" id="walletIn">0 ج</h3></div>
        <div class="wallet-box"><small>إجمالي المدفوعات</small><h3 class="red" id="walletOut">0 ج</h3></div>
        <div class="wallet-box"><small>صافي حركة الخزنة</small><h3 id="walletNet">0 ج</h3></div>
      </div>
    </div>

    <div class="section" style="margin-top:12px">
      <h3>➕ تسجيل حركة نقدية</h3>

      <label>نوع الحركة</label>
      <select id="cashType">
        <option value="cash_in">إيداع / مبلغ داخل الخزنة</option>
        <option value="cash_out">سحب / مبلغ خارج الخزنة</option>
      </select>

      <label>المبلغ بالجنيه</label>
      <input id="cashAmount" type="number" min="0.01" step="0.01">

      <label>التاريخ</label>
      <input id="cashDate" type="date">

      <label>سبب الحركة</label>
      <textarea id="cashDetails" placeholder="مثال: رأس مال أو إيداع نقدي"></textarea>

      <button class="primary" onclick="saveCashMovement()">حفظ الحركة</button>
    </div>

    <div class="section" style="margin-top:12px">
      <h3>📋 سجل حركة الخزنة</h3>
      <select id="walletFilter" onchange="renderWallet()">
        <option value="all">كل الحركات</option>
        <option value="in">المقبوضات فقط</option>
        <option value="out">المدفوعات فقط</option>
      </select>
      <div id="walletHistory"></div>
    </div>
  </section>

  <!-- المصروفات العامة -->
  <section id="expenses" class="page">

    <div class="section">
      <h3>🧾 تسجيل مصروف جديد</h3>

      <label>نوع المصروف</label>
      <select id="expenseCategory">
        <option value="إيجار">إيجار</option>
        <option value="كهرباء">كهرباء</option>
        <option value="مياه">مياه</option>
        <option value="نقل ومواصلات">نقل ومواصلات</option>
        <option value="صيانة">صيانة</option>
        <option value="رواتب وأجور">رواتب وأجور</option>
        <option value="مشتريات تشغيلية">مشتريات تشغيلية</option>
        <option value="اتصالات وإنترنت">اتصالات وإنترنت</option>
        <option value="ضيافة">ضيافة</option>
        <option value="ضرائب ورسوم">ضرائب ورسوم</option>
        <option value="مصروفات أخرى">مصروفات أخرى</option>
      </select>

      <label>المبلغ بالجنيه</label>
      <input id="expenseAmount" type="number" min="0.01" step="0.01" placeholder="المبلغ">

      <label>التاريخ</label>
      <input id="expenseDate" type="date">

      <label>تفاصيل المصروف</label>
      <textarea id="expenseDetails" placeholder="اكتب تفاصيل المصروف..."></textarea>

      <label>صورة الفاتورة أو الإيصال (اختياري)</label>
      <input id="expenseReceipt" type="file" accept="image/*">

      <button class="primary" onclick="saveExpense()">حفظ المصروف وخصمه من الخزنة</button>

      <p class="hint">سيتم تسجيل المصروف في سجل مستقل وخصم قيمته من رصيد الخزنة.</p>
    </div>

    <div class="section" style="margin-top:12px">
      <h3>📊 ملخص المصروفات</h3>

      <div class="wallet-summary">
        <div class="wallet-box">
          <small>إجمالي المصروفات</small>
          <h3 class="red" id="expensesTotal">0 ج</h3>
        </div>

        <div class="wallet-box">
          <small>عدد المصروفات</small>
          <h3 id="expensesCount">0</h3>
        </div>
      </div>

      <label>تصفية حسب النوع</label>
      <select id="expenseFilter" onchange="renderExpenses()">
        <option value="all">كل المصروفات</option>
        <option value="إيجار">إيجار</option>
        <option value="كهرباء">كهرباء</option>
        <option value="مياه">مياه</option>
        <option value="نقل ومواصلات">نقل ومواصلات</option>
        <option value="صيانة">صيانة</option>
        <option value="رواتب وأجور">رواتب وأجور</option>
        <option value="مشتريات تشغيلية">مشتريات تشغيلية</option>
        <option value="اتصالات وإنترنت">اتصالات وإنترنت</option>
        <option value="ضيافة">ضيافة</option>
        <option value="ضرائب ورسوم">ضرائب ورسوم</option>
        <option value="مصروفات أخرى">مصروفات أخرى</option>
      </select>

      <div id="expensesHistory"></div>
    </div>

  </section>

  <!-- التقارير المالية -->
  <section id="reports" class="page">
    <div class="section">
      <h3>📈 التقارير المالية</h3>

      <label>الفترة الزمنية</label>
      <select id="reportPeriod" onchange="toggleCustomReportDates();renderReports()">
        <option value="today">اليوم</option>
        <option value="week">هذا الأسبوع</option>
        <option value="month" selected>هذا الشهر</option>
        <option value="year">هذه السنة</option>
        <option value="custom">فترة مخصصة</option>
        <option value="all">كل الفترات</option>
      </select>

      <div id="customReportDates" class="hidden">
        <label>من تاريخ</label>
        <input id="reportFrom" type="date" onchange="renderReports()">
        <label>إلى تاريخ</label>
        <input id="reportTo" type="date" onchange="renderReports()">
      </div>

      <button class="primary" onclick="renderReports()">عرض التقرير</button>
      <button class="secondary" style="width:100%;margin-top:8px" onclick="exportReportCSV()">تنزيل التقرير Excel/CSV</button>
      <p class="hint" id="reportPeriodLabel"></p>
    </div>

    <div class="section" style="margin-top:12px">
      <h3>ملخص الفترة</h3>
      <div class="report-grid">
        <div class="report-box"><small>إجمالي المبيعات</small><h3 class="blue" id="reportSales">0 ج</h3></div>
        <div class="report-box"><small>إجمالي المشتريات</small><h3 id="reportPurchases">0 ج</h3></div>
        <div class="report-box"><small>إجمالي المصروفات</small><h3 class="red" id="reportExpenses">0 ج</h3></div>
        <div class="report-box"><small>إجمالي المقبوضات</small><h3 class="green" id="reportIncoming">0 ج</h3></div>
        <div class="report-box"><small>إجمالي المدفوعات</small><h3 class="red" id="reportOutgoing">0 ج</h3></div>
        <div class="report-box"><small>صافي الحركة النقدية</small><h3 id="reportNet">0 ج</h3></div>
        <div class="report-box"><small>عدد معاملات الأشخاص</small><h3 id="reportTransactions">0</h3></div>
        <div class="report-box"><small>عدد المصروفات</small><h3 id="reportExpenseCount">0</h3></div>
        <div class="report-box"><small>عدد حركات الخزنة اليدوية</small><h3 id="reportCashCount">0</h3></div>
      </div>
      <p class="hint">صافي الحركة النقدية = المقبوضات − المدفوعات. هذا الرقم يوضح حركة الأموال داخل وخارج الخزنة، وليس صافي الربح.</p>
    </div>

    <div class="section" style="margin-top:12px">
      <h3>تفصيل المصروفات حسب النوع</h3>
      <div id="reportCategories"></div>
    </div>
  </section>

  <!-- التنبيهات والنسخ الاحتياطي -->
  <section id="alerts" class="page">
    <div class="section">
      <h3>🔔 التنبيهات المالية</h3>
      <p class="hint">تظهر هنا الأرصدة المفتوحة والتنبيهات المتعلقة بالخزنة.</p>
      <div id="alertsSummary"></div>
      <button class="primary" onclick="renderAlerts()">تحديث التنبيهات</button>
    </div>

    <div class="section" style="margin-top:12px">
      <h3>💾 النسخ الاحتياطي</h3>
      <p class="hint">احفظ نسخة من معاملاتك وإيصالاتك وسجل المحادثة على جهازك. النسخة لا تتضمن الرقم السري.</p>
      <button class="primary" onclick="exportBackup()">تنزيل نسخة احتياطية</button>
      <label style="display:block;margin-top:14px">استعادة نسخة احتياطية</label>
      <input id="backupFile" type="file" accept=".json,application/json">
      <button class="secondary" style="width:100%;margin-top:6px" onclick="importBackup()">استعادة البيانات من ملف</button>
      <p class="hint" id="backupStatus">لم يتم إنشاء نسخة احتياطية من هذه النسخة بعد.</p>
    </div>
  </section>

  <!-- كشف الحساب -->
  <section id="detailsPage" class="page">
    <div class="section">
      <button class="secondary" onclick="showPage('people',document.querySelector('.nav button:nth-child(2)'))">رجوع للأشخاص</button>
      <div id="personDetails"></div>
    </div>
  </section>

</div>

<script>

const AUTH_KEY="ai_accountant_local_auth_v1";
const DB_KEY="ai_accountant_transactions_v2";
const CHAT_KEY="ai_accountant_chat_history_v1";
const BACKUP_META_KEY="ai_accountant_backup_meta_v1";

let inactivityTimer=null;
let chatHistory=loadChatHistory();
let transactions=loadTransactions();
let pendingAttachment=null;
let ocrWorker=null;
let ocrBusy=false;

/* تسجيل الدخول */

function bytesToHex(bytes){
  return [...new Uint8Array(bytes)].map(b=>b.toString(16).padStart(2,"0")).join("");
}

async function hashPin(pin){
  const data=new TextEncoder().encode(pin);

  if(window.crypto&&crypto.subtle){
    return bytesToHex(await crypto.subtle.digest("SHA-256",data));
  }

  let h=2166136261;

  for(let i=0;i<pin.length;i++){
    h^=pin.charCodeAt(i);
    h=Math.imul(h,16777619);
  }

  return "fallback-"+(h>>>0).toString(16);
}

function getAuth(){
  try{return JSON.parse(localStorage.getItem(AUTH_KEY)||"null")}
  catch(e){return null}
}

function initLogin(){
  const auth=getAuth();

  document.getElementById("setupFields").classList.toggle("hidden",!!auth);
  document.getElementById("unlockFields").classList.toggle("hidden",!auth);

  document.getElementById("loginIntro").textContent=
    auth?"أدخل الرقم السري لفتح حسابك.":"أهلاً بك. أنشئ بيانات الدخول لأول مرة.";
}

async function createAccount(){
  const name=document.getElementById("ownerName").value.trim();
  const pin=document.getElementById("newPin").value;
  const confirmPin=document.getElementById("confirmPin").value;
  const error=document.getElementById("loginError");

  error.textContent="";

  if(name.length<2){error.textContent="اكتب اسمًا صحيحًا.";return}
  if(!/^\d{4,8}$/.test(pin)){error.textContent="الرقم السري لازم يكون من 4 إلى 8 أرقام.";return}
  if(pin!==confirmPin){error.textContent="الرقمان السريان غير متطابقين.";return}

  try{
    localStorage.setItem(AUTH_KEY,JSON.stringify({
      name,
      pinHash:await hashPin(pin),
      createdAt:new Date().toISOString()
    }));

    openApp(name);
  }catch(e){
    error.textContent="تعذر حفظ بيانات الدخول.";
  }
}

async function unlockAccount(){
  const pin=document.getElementById("loginPin").value;
  const error=document.getElementById("loginError");
  error.textContent="";

  const auth=getAuth();

  if(!auth){initLogin();return}

  if(await hashPin(pin)!==auth.pinHash){
    error.textContent="الرقم السري غير صحيح.";
    return;
  }

  openApp(auth.name||"");
}

function openApp(name){
  document.getElementById("loginScreen").style.display="none";
  document.getElementById("appShell").style.display="block";
  document.getElementById("welcomeLine").textContent="أهلاً "+name+" — بياناتك محفوظة على هذا الجهاز";
  document.getElementById("loginPin").value="";

  updateDashboard();
  renderWallet();
  renderExpenses();
  renderReports();
  renderAlerts();
  updateBackupStatus();
  startAutoLock();
}

function lockApp(){
  clearTimeout(inactivityTimer);
  document.getElementById("appShell").style.display="none";
  document.getElementById("loginScreen").style.display="flex";
  document.getElementById("loginPin").value="";
  document.getElementById("loginError").textContent="";
  initLogin();
}

function startAutoLock(){
  const reset=()=>{
    clearTimeout(inactivityTimer);
    inactivityTimer=setTimeout(lockApp,3*60*1000);
  };

  ["click","touchstart","keydown"].forEach(ev=>
    document.addEventListener(ev,reset,{passive:true})
  );

  reset();
}

document.addEventListener("visibilitychange",()=>{
  if(document.hidden&&document.getElementById("appShell").style.display==="block"){
    lockApp();
  }
});

/* التخزين */

function loadTransactions(){
  try{
    const current=localStorage.getItem(DB_KEY);

    if(current)return JSON.parse(current);

    const old=localStorage.getItem("transactions");

    if(old){
      const parsed=JSON.parse(old);
      localStorage.setItem(DB_KEY,JSON.stringify(parsed));
      return parsed;
    }
  }catch(e){console.error(e)}

  return [];
}

function saveData(){
  try{
    localStorage.setItem(DB_KEY,JSON.stringify(transactions));
    if(document.getElementById("alertsSummary")) renderAlerts();
    return true;
  }catch(e){
    alert("مساحة التخزين غير كافية. حاول استخدام صور أصغر.");
    return false;
  }
}

/* أدوات عامة */

function money(n){
  return Number(n||0).toLocaleString("en-US",{maximumFractionDigits:2});
}

function today(){
  const d=new Date();
  return `${d.getFullYear()}-${String(d.getMonth()+1).padStart(2,'0')}-${String(d.getDate()).padStart(2,'0')}`;
}

function showPage(id,button){
  document.querySelectorAll(".page").forEach(p=>p.classList.remove("active"));
  document.getElementById(id).classList.add("active");

  document.querySelectorAll(".nav button").forEach(b=>b.classList.remove("active"));

  if(button)button.classList.add("active");

  if(id==="people")renderPeople();
  if(id==="wallet")renderWallet();
  if(id==="expenses")renderExpenses();
  if(id==="reports")renderReports();

  updateDashboard();
  if(id==="alerts"){renderAlerts();updateBackupStatus();}
}

/* التقارير المالية */

function dateKeyLocal(date){
  return `${date.getFullYear()}-${String(date.getMonth()+1).padStart(2,"0")}-${String(date.getDate()).padStart(2,"0")}`;
}

function getReportRange(period,from,to){
  const now=new Date();
  const current=today();

  if(period==="all")return {from:"0000-01-01",to:"9999-12-31",label:"كل الفترات"};

  if(period==="custom"){
    const start=from||current;
    const end=to||current;
    if(start>end)return {from:end,to:start,label:"من "+end+" إلى "+start};
    return {from:start,to:end,label:"من "+start+" إلى "+end};
  }

  if(period==="today")return {from:current,to:current,label:"اليوم: "+current};

  if(period==="week"){
    const start=new Date(now.getFullYear(),now.getMonth(),now.getDate());
    const day=(start.getDay()+6)%7;
    start.setDate(start.getDate()-day);
    const end=new Date(start.getFullYear(),start.getMonth(),start.getDate()+6);
    return {from:dateKeyLocal(start),to:dateKeyLocal(end),label:"هذا الأسبوع: "+dateKeyLocal(start)+" إلى "+dateKeyLocal(end)};
  }

  if(period==="month"){
    const start=new Date(now.getFullYear(),now.getMonth(),1);
    const end=new Date(now.getFullYear(),now.getMonth()+1,0);
    return {from:dateKeyLocal(start),to:dateKeyLocal(end),label:"هذا الشهر: "+dateKeyLocal(start)+" إلى "+dateKeyLocal(end)};
  }

  if(period==="year"){
    const start=new Date(now.getFullYear(),0,1);
    const end=new Date(now.getFullYear(),11,31);
    return {from:dateKeyLocal(start),to:dateKeyLocal(end),label:"هذه السنة: "+dateKeyLocal(start)+" إلى "+dateKeyLocal(end)};
  }

  return {from:current,to:current,label:current};
}

function toggleCustomReportDates(){
  const custom=document.getElementById("reportPeriod").value==="custom";
  document.getElementById("customReportDates").classList.toggle("hidden",!custom);

  if(custom){
    if(!document.getElementById("reportFrom").value)document.getElementById("reportFrom").value=today();
    if(!document.getElementById("reportTo").value)document.getElementById("reportTo").value=today();
  }
}

function renderReports(){
  const period=document.getElementById("reportPeriod");
  if(!period)return;

  toggleCustomReportDates();

  const range=getReportRange(
    period.value,
    document.getElementById("reportFrom").value,
    document.getElementById("reportTo").value
  );

  document.getElementById("reportPeriodLabel").textContent=range.label;

  const list=transactions.filter(t=>{
    const date=String(t.date||"");
    return date>=range.from&&date<=range.to;
  });

  let sales=0,purchases=0,expenses=0,incoming=0,outgoing=0;
  let personCount=0,expenseCount=0,cashCount=0;
  const categories={};

  list.forEach(t=>{
    const amount=Number(t.amount)||0;

    if(t.type==="sale"){
      sales+=amount;
      personCount++;
    }else if(t.type==="purchase"){
      purchases+=amount;
      personCount++;
    }else if(t.type==="receive"){
      incoming+=amount;
      personCount++;
    }else if(t.type==="pay"){
      outgoing+=amount;
      personCount++;
    }else if(t.type==="cash_in"){
      incoming+=amount;
      cashCount++;
    }else if(t.type==="cash_out"){
      outgoing+=amount;
      cashCount++;
    }else if(t.type==="expense"){
      expenses+=amount;
      outgoing+=amount;
      expenseCount++;
      const category=t.category||"مصروفات أخرى";
      categories[category]=(categories[category]||0)+amount;
    }
  });

  const net=incoming-outgoing;

  document.getElementById("reportSales").textContent=money(sales)+" ج";
  document.getElementById("reportPurchases").textContent=money(purchases)+" ج";
  document.getElementById("reportExpenses").textContent=money(expenses)+" ج";
  document.getElementById("reportIncoming").textContent=money(incoming)+" ج";
  document.getElementById("reportOutgoing").textContent=money(outgoing)+" ج";
  document.getElementById("reportNet").textContent=money(net)+" ج";
  document.getElementById("reportNet").className=net>=0?"green":"red";
  document.getElementById("reportTransactions").textContent=personCount;
  document.getElementById("reportExpenseCount").textContent=expenseCount;
  document.getElementById("reportCashCount").textContent=cashCount;

  const categoryBox=document.getElementById("reportCategories");
  categoryBox.innerHTML="";

  const entries=Object.entries(categories).sort((a,b)=>b[1]-a[1]);

  if(!entries.length){
    categoryBox.textContent="لا توجد مصروفات خلال الفترة المحددة.";
  }else{
    entries.forEach(([category,total])=>{
      const row=document.createElement("div");
      row.className="report-category";

      const name=document.createElement("span");
      name.textContent=category;

      const value=document.createElement("b");
      value.textContent=money(total)+" ج";
      value.className="red";

      row.append(name,value);
      categoryBox.appendChild(row);
    });
  }
}

/* إضافة معاملة */

function addTransaction(name,type,amount,date,details,receipt){
  const tx={
    id:(crypto.randomUUID?crypto.randomUUID():String(Date.now()+Math.random())),
    name:name.trim(),
    type,
    amount:Number(amount),
    date,
    details:details||"",
    receipt:receipt||""
  };

  transactions.push(tx);

  if(!saveData()){
    transactions.pop();
    return false;
  }

  updateDashboard();
  renderPeople();
  renderWallet();
  renderExpenses();
  renderReports();

  return true;
}

// استخراج الدفعة المذكورة في وصف البيع أو الشراء وتحويلها لحركة مالية مستقلة.
function paymentFromDetails(type,details,total){
  const n=normalizeText(details);
  if(!n)return {amount:0,needsClarification:false};

  // في البيع: «دفع/سدد/حول» تعني أن العميل دفع لك.
  // في الشراء: «دفعت/دفعنا/سددت/حولت» تعني أنك دفعت للمورد.
  const mentionsPayment = type==="sale"
    ? /(دفع|سدد|حول|استلمت|قبضت)/.test(n)
    : type==="purchase"
      ? /(دفعت|دفعنا|سددت|سددنا|حولت|حولنا|تم الدفع|مدفوع)/.test(n)
      : false;

  if(!mentionsPayment)return {amount:0,needsClarification:false};

  if(/(دفع كله|دفع كامل|مدفوع كله|سدد بالكامل|كاش بالكامل|نقدا بالكامل)/.test(n)){
    return {amount:total,needsClarification:false};
  }

  const amounts=extractAmounts(n);
  if(!amounts.length)return {amount:0,needsClarification:true};
  return {amount:amounts[0],needsClarification:false};
}

function saveTransaction(){
  const name=document.getElementById("personName").value.trim();
  const type=document.getElementById("type").value;
  const amount=Number(document.getElementById("amount").value);
  const date=document.getElementById("date").value;
  const details=document.getElementById("details").value.trim();
  const file=document.getElementById("receipt").files[0];

  if(!name||!Number.isFinite(amount)||amount<=0||!date){
    alert("أدخل الاسم والمبلغ والتاريخ بشكل صحيح.");
    return;
  }

  const payment=paymentFromDetails(type,details,amount);
  if(payment.needsClarification){
    alert("الوصف يذكر وجود دفعة، لكن لم أجد مبلغها. اكتب مثلًا: دفع 500000 جنيه.");
    return;
  }

  const save=(receipt)=>{
    const old=transactions.slice();
    const id=()=>crypto.randomUUID?crypto.randomUUID():String(Date.now()+Math.random());
    transactions.push({id:id(),name:name.trim(),type,amount,date,details,receipt:receipt||""});

    if(payment.amount>0){
      const paymentType=type==="sale"?"receive":"pay";
      transactions.push({
        id:id(),name:name.trim(),type:paymentType,amount:Number(payment.amount),date,
        details:"دفعة مستخرجة تلقائيًا من وصف المعاملة: "+details,receipt:""
      });
    }

    if(!saveData()){
      transactions=old;
      return;
    }

    updateDashboard();
    renderPeople();
    renderWallet();
    renderExpenses();
    renderReports();
    clearForm();
    alert(payment.amount>0
      ? "تم حفظ المعاملة والدفعة المذكورة في الوصف، وتحديث كشف الحساب والخزنة والتقارير."
      : "تم حفظ المعاملة.");
  };

  if(file){
    const reader=new FileReader();
    reader.onload=()=>save(reader.result);
    reader.onerror=()=>alert("تعذر قراءة صورة الإيصال.");
    reader.readAsDataURL(file);
  }else{
    save("");
  }
}

function clearForm(){
  ["personName","amount","details","receipt"].forEach(id=>{
    document.getElementById(id).value="";
  });
  document.getElementById("date").value=today();
}

/* المصروفات العامة */

function saveExpense(){
  const category=document.getElementById("expenseCategory").value;
  const amount=Number(document.getElementById("expenseAmount").value);
  const date=document.getElementById("expenseDate").value;
  const details=document.getElementById("expenseDetails").value.trim();
  const file=document.getElementById("expenseReceipt").files[0];

  if(!Number.isFinite(amount)||amount<=0||!date){
    alert("أدخل مبلغ المصروف والتاريخ بشكل صحيح.");
    return;
  }

  const wallet=getWalletSummary();

  if(amount>wallet.balance){
    if(!confirm("المصروف أكبر من رصيد الخزنة الحالي. هل تريد تسجيله رغم ذلك؟")){
      return;
    }
  }

  const save=(receipt)=>{
    const oldLength=transactions.length;

    transactions.push({
      id:(crypto.randomUUID?crypto.randomUUID():String(Date.now()+Math.random())),
      name:"المصروفات",
      type:"expense",
      amount,
      date,
      category,
      details,
      receipt:receipt||""
    });

    if(!saveData()){
      transactions.length=oldLength;
      return;
    }

    document.getElementById("expenseAmount").value="";
    document.getElementById("expenseDetails").value="";
    document.getElementById("expenseReceipt").value="";
    document.getElementById("expenseDate").value=today();

    updateDashboard();
    renderWallet();
    renderExpenses();
    renderReports();

    alert("تم تسجيل المصروف وخصمه من الخزنة.");
  };

  if(file){
    if(!file.type.startsWith("image/")){
      alert("اختر صورة صحيحة.");
      return;
    }

    if(file.size>5*1024*1024){
      alert("حجم الصورة أكبر من 5 ميجابايت.");
      return;
    }

    const reader=new FileReader();
    reader.onload=()=>save(reader.result);
    reader.onerror=()=>alert("تعذر قراءة صورة الإيصال.");
    reader.readAsDataURL(file);
  }else{
    save("");
  }
}

function getExpenses(){
  return transactions.filter(t=>t.type==="expense");
}

function renderExpenses(){
  const expenses=getExpenses();

  const total=expenses.reduce((sum,t)=>sum+Number(t.amount||0),0);

  document.getElementById("expensesTotal").textContent=money(total)+" ج";
  document.getElementById("expensesCount").textContent=expenses.length;
  document.getElementById("totalExpenses").textContent=money(total)+" ج";

  const filter=document.getElementById("expenseFilter").value;
  const box=document.getElementById("expensesHistory");

  box.innerHTML="";

  let list=expenses.slice().sort((a,b)=>String(b.date).localeCompare(String(a.date)));

  if(filter!=="all"){
    list=list.filter(t=>t.category===filter);
  }

  if(!list.length){
    box.textContent="لا توجد مصروفات مسجلة في هذا التصنيف.";
    return;
  }

  list.forEach(t=>{
    const div=document.createElement("div");
    div.className="transaction";

    const title=document.createElement("b");
    title.textContent=t.category||"مصروف عام";
    title.className="red";

    const amount=document.createElement("div");
    amount.textContent=money(t.amount)+" جنيه";
    amount.className="red";

    const date=document.createElement("small");
    date.textContent="التاريخ: "+t.date;

    div.append(title,amount,date);

    if(t.details){
      const p=document.createElement("p");
      p.textContent=t.details;
      div.appendChild(p);
    }

    if(t.receipt){
      const img=document.createElement("img");
      img.src=t.receipt;
      img.alt="إيصال المصروف";
      div.appendChild(img);
    }

    const del=document.createElement("button");
    del.className="danger";
    del.textContent="حذف المصروف";

    del.onclick=()=>{
      if(!confirm("هل تريد حذف هذا المصروف؟ سيتم إعادة المبلغ إلى رصيد الخزنة."))return;

      const old=transactions.slice();
      transactions=transactions.filter(x=>x.id!==t.id);

      if(!saveData()){
        transactions=old;
        return;
      }

      updateDashboard();
      renderWallet();
      renderExpenses();
      renderReports();
    };

    div.appendChild(del);
    box.appendChild(div);
  });
}

/* حسابات الأشخاص */

function getPerson(name){
  return transactions.filter(t=>
    t.name&&
    t.name.toLowerCase()===name.toLowerCase()&&
    !["cash_in","cash_out","expense"].includes(t.type)
  );
}

function calculate(name){
  const list=getPerson(name);
  let owed=0,debt=0,sales=0,purchases=0,received=0,paid=0;

  list.forEach(t=>{
    if(t.type==="sale"){owed+=t.amount;sales+=t.amount}
    if(t.type==="purchase"){debt+=t.amount;purchases+=t.amount}
    if(t.type==="receive"){owed-=t.amount;received+=t.amount}
    if(t.type==="pay"){debt-=t.amount;paid+=t.amount}
  });

  return {owed,debt,sales,purchases,received,paid,list};
}

/* الخزنة */

function getWalletMovements(){
  return transactions
    .filter(t=>["receive","pay","cash_in","cash_out","expense"].includes(t.type))
    .map(t=>({
      ...t,
      direction:["receive","cash_in"].includes(t.type)?"in":"out",
      title:
        t.type==="receive"?"دفعة مستلمة من "+t.name:
        t.type==="pay"?"دفعة مدفوعة إلى "+t.name:
        t.type==="cash_in"?"إيداع نقدي":
        t.type==="expense"?"مصروف: "+(t.category||"مصروف عام"):
        "سحب نقدي"
    }))
    .sort((a,b)=>String(b.date).localeCompare(String(a.date)));
}

function getWalletSummary(){
  let incoming=0,outgoing=0;

  transactions.forEach(t=>{
    if(t.type==="receive"||t.type==="cash_in"){
      incoming+=Number(t.amount)||0;
    }

    if(t.type==="pay"||t.type==="cash_out"||t.type==="expense"){
      outgoing+=Number(t.amount)||0;
    }
  });

  return {incoming,outgoing,balance:incoming-outgoing};
}

function saveCashMovement(){
  const type=document.getElementById("cashType").value;
  const amount=Number(document.getElementById("cashAmount").value);
  const date=document.getElementById("cashDate").value;
  const details=document.getElementById("cashDetails").value.trim();

  if(!Number.isFinite(amount)||amount<=0||!date){
    alert("أدخل المبلغ والتاريخ بشكل صحيح.");
    return;
  }

  const summary=getWalletSummary();

  if(type==="cash_out"&&amount>summary.balance){
    if(!confirm("المبلغ أكبر من رصيد الخزنة. هل تريد تسجيل السحب رغم ذلك؟"))return;
  }

  if(addTransaction("الخزنة",type,amount,date,details,"")){
    document.getElementById("cashAmount").value="";
    document.getElementById("cashDetails").value="";
    document.getElementById("cashDate").value=today();
    renderWallet();
    alert("تم تسجيل حركة الخزنة.");
  }
}

function renderWallet(){
  const summary=getWalletSummary();

  document.getElementById("walletCurrent").textContent=money(summary.balance)+" ج";
  document.getElementById("walletIn").textContent=money(summary.incoming)+" ج";
  document.getElementById("walletOut").textContent=money(summary.outgoing)+" ج";
  document.getElementById("walletNet").textContent=money(summary.balance)+" ج";

  document.getElementById("walletCurrent").className=summary.balance>=0?"green":"red";
  document.getElementById("walletNet").className=summary.balance>=0?"green":"red";

  const history=document.getElementById("walletHistory");
  const filter=document.getElementById("walletFilter").value;

  history.innerHTML="";

  let movements=getWalletMovements();

  if(filter==="in")movements=movements.filter(m=>m.direction==="in");
  if(filter==="out")movements=movements.filter(m=>m.direction==="out");

  if(!movements.length){
    history.textContent="لا توجد حركات مسجلة في الخزنة.";
    return;
  }

  movements.forEach(m=>{
    const div=document.createElement("div");
    div.className="wallet-movement";

    const title=document.createElement("b");
    title.textContent=m.title;
    title.className=m.direction==="in"?"green":"red";

    const amount=document.createElement("div");
    amount.textContent=(m.direction==="in"?"+ ":"- ")+money(m.amount)+" جنيه";
    amount.className=m.direction==="in"?"green":"red";

    const date=document.createElement("small");
    date.textContent="التاريخ: "+m.date;

    div.append(title,amount,date);

    if(m.details){
      const details=document.createElement("div");
      details.textContent=m.details;
      div.appendChild(details);
    }

    history.appendChild(div);
  });
}

/* لوحة التحكم */

function updateDashboard(){
  let owed=0,debt=0,sales=0;

  transactions.forEach(t=>{
    if(t.type==="sale"){owed+=t.amount;sales+=t.amount}
    if(t.type==="purchase")debt+=t.amount;
    if(t.type==="receive")owed-=t.amount;
    if(t.type==="pay")debt-=t.amount;
  });

  const wallet=getWalletSummary();
  const expenses=getExpenses().reduce((sum,t)=>sum+Number(t.amount||0),0);

  const people=[
    ...new Set(
      transactions
        .filter(t=>!["cash_in","cash_out","expense"].includes(t.type)&&t.name)
        .map(t=>t.name.toLowerCase())
    )
  ];

  document.getElementById("totalOwed").textContent=money(owed)+" ج";
  document.getElementById("totalDebt").textContent=money(debt)+" ج";
  document.getElementById("totalSales").textContent=money(sales)+" ج";
  document.getElementById("cashBalance").textContent=money(wallet.balance)+" ج";
  document.getElementById("totalExpenses").textContent=money(expenses)+" ج";
  document.getElementById("totalPeople").textContent=people.length;

  document.getElementById("cashBalance").className=wallet.balance>=0?"green":"red";
}

/* عرض الأشخاص */

function renderPeople(){
  const box=document.getElementById("peopleList");
  const search=(document.getElementById("searchPeople").value||"").toLowerCase();

  const names=[
    ...new Set(
      transactions
        .filter(t=>!["cash_in","cash_out","expense"].includes(t.type)&&t.name)
        .map(t=>t.name)
    )
  ];

  box.innerHTML="";

  names.filter(n=>n.toLowerCase().includes(search)).forEach(name=>{
    const c=calculate(name);
    const div=document.createElement("div");
    div.className="person";

    const title=document.createElement("b");
    title.textContent=name;

    const balance=document.createElement("p");
    balance.textContent="لك عنده: "+money(c.owed)+" جنيه | عليك له: "+money(c.debt)+" جنيه";

    const btn=document.createElement("button");
    btn.className="secondary";
    btn.textContent="كشف الحساب";
    btn.onclick=()=>showPerson(name);

    div.append(title,balance,btn);
    box.appendChild(div);
  });

  if(!box.children.length)box.textContent="لا يوجد أشخاص مطابقون للبحث.";
}

/* كشف الحساب */

function showPerson(name){
  const c=calculate(name);
  const box=document.getElementById("personDetails");

  box.innerHTML="";

  const h=document.createElement("h3");
  h.textContent="كشف حساب: "+name;
  box.appendChild(h);

  const summary=document.createElement("div");

  summary.innerHTML=`
    <p class="green">مستحقاتك عنده: ${money(c.owed)} جنيه</p>
    <p class="red">مستحقاتك عليه: ${money(c.debt)} جنيه</p>
    <p>إجمالي المبيعات: ${money(c.sales)} جنيه</p>
    <p>إجمالي المشتريات: ${money(c.purchases)} جنيه</p>
    <p>الدفعات المستلمة: ${money(c.received)} جنيه</p>
    <p>الدفعات المدفوعة: ${money(c.paid)} جنيه</p>
  `;

  box.appendChild(summary);

  const heading=document.createElement("h4");
  heading.textContent="سجل المعاملات والإيصالات";
  box.appendChild(heading);

  c.list.slice().reverse().forEach(t=>{
    const div=document.createElement("div");
    div.className="transaction";

    const labels={
      sale:"بعت له",
      purchase:"اشتريت منه",
      receive:"دفعة استلمتها",
      pay:"دفعة دفعتها"
    };

    const info=document.createElement("div");
    info.textContent=labels[t.type]+" | "+money(t.amount)+" جنيه | "+t.date;
    div.appendChild(info);

    if(t.details){
      const p=document.createElement("p");
      p.textContent=t.details;
      div.appendChild(p);
    }

    if(t.receipt){
      const img=document.createElement("img");
      img.src=t.receipt;
      img.alt="إيصال المعاملة";
      div.appendChild(img);
    }

    const del=document.createElement("button");
    del.className="danger";
    del.textContent="حذف المعاملة";

    del.onclick=()=>{
      if(confirm("هل تريد حذف المعاملة؟")){
        const old=transactions.slice();
        transactions=transactions.filter(x=>x.id!==t.id);

        if(!saveData()){
          transactions=old;
          return;
        }

        showPerson(name);
        updateDashboard();
        renderWallet();
        renderReports();
      }
    };

    div.appendChild(del);
    box.appendChild(div);
  });

  document.querySelectorAll(".page").forEach(p=>p.classList.remove("active"));
  document.getElementById("detailsPage").classList.add("active");
}

/* الشات */

function loadChatHistory(){
  try{
    const saved=JSON.parse(localStorage.getItem(CHAT_KEY)||"[]");
    return Array.isArray(saved)?saved.slice(-100):[];
  }catch(e){return []}
}

function saveChatHistory(){
  try{
    chatHistory=chatHistory.slice(-100);
    localStorage.setItem(CHAT_KEY,JSON.stringify(chatHistory));
  }catch(e){console.warn("تعذر حفظ سجل المحادثة",e)}
}

function renderChatHistory(){
  const box=document.getElementById("chatbox");
  if(!box)return;
  box.innerHTML="";
  chatHistory.forEach(item=>{
    const div=document.createElement("div");
    div.className="message "+(item.type==="user"?"user":"bot");
    const p=document.createElement("div");
    p.textContent=item.text||"";
    div.appendChild(p);
    box.appendChild(div);
  });
  box.scrollTop=box.scrollHeight;
}

function clearChatHistory(){
  if(!confirm("هل تريد مسح سجل المحادثة؟ لن يتم حذف المعاملات أو الإيصالات المحفوظة."))return;
  chatHistory=[];
  saveChatHistory();
  renderChatHistory();
  addMessage("تم مسح سجل المحادثة فقط. بيانات الحسابات والمعاملات لم تتأثر.","bot");
}

function addMessage(text,type,imageData){
  const box=document.getElementById("chatbox");
  const div=document.createElement("div");
  div.className="message "+type;
  const p=document.createElement("div");
  p.textContent=text;
  div.appendChild(p);
  if(imageData){
    const img=document.createElement("img");
    img.src=imageData;
    img.alt="المرفق المرسل";
    div.appendChild(img);
  }
  box.appendChild(div);
  box.scrollTop=box.scrollHeight;
  chatHistory.push({text:String(text||""),type:type==="user"?"user":"bot",time:Date.now()});
  saveChatHistory();
}

function selectChatAttachment(event){
  const file=event.target.files&&event.target.files[0];
  if(!file)return;

  if(!file.type.startsWith("image/")){
    alert("ارفق صورة من فضلك.");
    event.target.value="";
    return;
  }

  if(file.size>5*1024*1024){
    alert("حجم الصورة أكبر من 5 ميجابايت.");
    event.target.value="";
    return;
  }

  const reader=new FileReader();

  reader.onload=()=>{
    pendingAttachment=reader.result;
    document.getElementById("previewImage").src=pendingAttachment;
    document.getElementById("attachmentPreview").style.display="block";
  };

  reader.onerror=()=>alert("تعذر فتح الصورة.");
  reader.readAsDataURL(file);
}

function clearAttachment(){
  pendingAttachment=null;
  document.getElementById("chatFile").value="";
  document.getElementById("attachmentPreview").style.display="none";
  document.getElementById("previewImage").removeAttribute("src");
  const status=document.getElementById("ocrStatus");
  if(status)status.textContent="";
}

async function readReceiptImage(){
  if(!pendingAttachment){addMessage("ارفق صورة الإيصال أولًا.","bot");return;}
  if(ocrBusy)return;
  if(!window.Tesseract){
    addMessage("تعذر تحميل محرك قراءة الإيصالات. تأكد من اتصال الإنترنت ثم أعد فتح التطبيق.","bot");
    return;
  }
  ocrBusy=true;
  const btn=document.getElementById("readReceiptBtn");
  const status=document.getElementById("ocrStatus");
  if(btn)btn.disabled=true;
  if(status)status.textContent="جاري قراءة الإيصال... قد يستغرق ذلك بعض الوقت.";
  try{
    if(!ocrWorker){
      ocrWorker=await Tesseract.createWorker("ara+eng",1,{
        logger:m=>{if(status&&m.status==="recognizing text")status.textContent="جاري قراءة الإيصال: "+Math.round((m.progress||0)*100)+"%";}
      });
    }
    const result=await ocrWorker.recognize(pendingAttachment);
    const extracted=String(result.data.text||"").trim();
    if(!extracted){
      addMessage("لم أتمكن من استخراج نص واضح من الصورة. جرّب صورة أوضح وبإضاءة جيدة.","bot");
      if(status)status.textContent="لم يتم العثور على نص واضح.";
      return;
    }
    addMessage("النص المستخرج من الإيصال (راجعه لأن القراءة قد تخطئ):\n"+extracted+"\n\nاكتب اسم الشخص ونوع العملية، وحدد المبلغ والمدفوع بعد مراجعة النص. لن تُسجل أي معاملة تلقائيًا.","bot");
    const input=document.getElementById("chatInput");
    if(input&&!input.value.trim())input.value="بيانات الإيصال: "+extracted.slice(0,700);
    if(status)status.textContent="انتهت القراءة. راجع النص قبل استخدامه.";
  }catch(err){
    console.error(err);
    addMessage("حصلت مشكلة أثناء قراءة الصورة. تأكد من الإنترنت وجودة الصورة ثم حاول مرة أخرى.","bot");
    if(status)status.textContent="تعذرت قراءة الإيصال.";
  }finally{
    ocrBusy=false;
    if(btn)btn.disabled=false;
  }
}

function sendMessage(){
  const input=document.getElementById("chatInput");
  const text=input.value.trim();

  if(!text&&!pendingAttachment)return;

  addMessage(text||"إيصال مرفق","user",pendingAttachment);

  const attachment=pendingAttachment;
  input.value="";
  clearAttachment();

  processMessage(text,attachment);
}

function escapeHTML(s){
  return String(s).replace(/[&<>"']/g,c=>({
    "&":"&amp;","<":"&lt;",">":"&gt;",'"':"&quot;","'":"&#39;"
  }[c]));
}

/* مسودة المعاملة */

function saveChatTransaction(name,type,amount,paid,date,details,receipt){
  if(!name||!Number.isFinite(amount)||amount<=0||!Number.isFinite(paid)||paid<0||paid>amount){
    addMessage("راجع الاسم والمبلغ والمدفوع قبل الحفظ.","bot");
    return;
  }

  const draft=document.createElement("div");
  draft.className="draft";

  const content=document.createElement("div");

  content.innerHTML=`
    <strong>راجع البيانات قبل الحفظ</strong>
    <p>الشخص: ${escapeHTML(name)}</p>
    <p>النوع: ${type==="sale"?"بيع":"شراء"}</p>
    <p>الإجمالي: ${money(amount)} جنيه</p>
    <p>المدفوع: ${money(paid)} جنيه</p>
    <p>المتبقي: ${money(amount-paid)} جنيه</p>
    <p>التاريخ: ${date}</p>
    <p>${receipt?"يوجد إيصال مرفق":"لا يوجد إيصال"}</p>
  `;

  draft.appendChild(content);

  if(receipt){
    const img=document.createElement("img");
    img.src=receipt;
    img.style.cssText="max-width:100%;max-height:150px;display:block;margin:8px auto";
    draft.appendChild(img);
  }

  const confirmBtn=document.createElement("button");
  confirmBtn.className="primary";
  confirmBtn.textContent="تأكيد وحفظ";

  confirmBtn.onclick=()=>{
  