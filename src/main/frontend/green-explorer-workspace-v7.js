/* Green Explorer workspace companions: visual only, no network or account writes. */
const workspaceArt = {
  packing: `<svg viewBox="0 0 160 150" aria-hidden="true"><defs><clipPath id="bag"><rect x="35" y="37" width="90" height="95" rx="29"/></clipPath></defs><ellipse cx="80" cy="139" rx="48" ry="6" fill="#263b28" opacity=".13"/><path d="M64 38V24Q80 8 96 24V38" fill="none" stroke="#426b4c" stroke-width="9"/><rect x="21" y="72" width="25" height="51" rx="10" fill="#c67d62"/><rect x="114" y="72" width="25" height="51" rx="10" fill="#c67d62"/><rect x="35" y="37" width="90" height="95" rx="29" fill="#e2eab7" stroke="#386b48" stroke-width="3"/><rect id="bagFill" x="35" y="132" width="90" height="0" fill="#91c56c" clip-path="url(#bag)"/><path d="M39 61Q80 36 121 61" stroke="#386b48" stroke-width="3" fill="none"/><rect x="50" y="91" width="60" height="29" rx="10" fill="#f8d9a3" stroke="#386b48" stroke-width="2"/><path d="M54 99H106" stroke="#a87c4a" stroke-width="2"/><circle cx="65" cy="76" r="4" fill="#234833"/><circle cx="95" cy="76" r="4" fill="#234833"/><circle cx="56" cy="84" r="4" fill="#eab49e"/><circle cx="104" cy="84" r="4" fill="#eab49e"/><path d="M74 82Q80 91 86 82" fill="none" stroke="#234833" stroke-width="3" stroke-linecap="round"/><path d="M132 25l3 8 8 3-8 3-3 8-3-8-8-3 8-3z" fill="#edba60"/></svg>`,
  budget: `<svg viewBox="0 0 160 150" aria-hidden="true"><ellipse cx="81" cy="137" rx="53" ry="6" fill="#263b28" opacity=".13"/><g id="pig"><path d="M36 64L26 40Q42 35 59 50M106 49Q122 32 135 41L125 64" fill="#eca4b4" stroke="#a96078" stroke-width="3"/><ellipse cx="80" cy="88" rx="60" ry="43" fill="#f6b8c7" stroke="#a96078" stroke-width="3"/><rect x="39" y="117" width="22" height="16" rx="7" fill="#d9849d"/><rect x="100" y="117" width="22" height="16" rx="7" fill="#d9849d"/><path d="M139 83Q158 76 150 65Q140 63 145 73" fill="none" stroke="#a96078" stroke-width="3"/><path d="M67 52h27" stroke="#a96078" stroke-width="5" stroke-linecap="round"/><ellipse cx="80" cy="98" rx="24" ry="15" fill="#e78fa8"/><circle cx="73" cy="98" r="3" fill="#a96078"/><circle cx="87" cy="98" r="3" fill="#a96078"/><circle cx="54" cy="80" r="4" fill="#48333b"/><circle cx="106" cy="80" r="4" fill="#48333b"/><path id="pigMouth" d="M72 117Q80 122 88 117" fill="none" stroke="#794957" stroke-width="2.8" stroke-linecap="round"/></g><g id="coin"><circle cx="80" cy="20" r="16" fill="#f6d67d" stroke="#bf924b" stroke-width="3"/><text x="80" y="25" text-anchor="middle" font-size="13" font-weight="800" fill="#795b28">Rp</text></g></svg>`,
  calendar: `<svg viewBox="0 0 160 150" aria-hidden="true"><ellipse cx="80" cy="138" rx="52" ry="6" fill="#263b28" opacity=".13"/><g transform="rotate(-7 80 75)"><rect x="25" y="31" width="110" height="101" rx="18" fill="#fffdf2" stroke="#49765a" stroke-width="3"/><path d="M25 49Q25 31 43 31H117Q135 31 135 49V58H25Z" fill="#81b989"/><path d="M51 22v21M109 22v21" stroke="#49765a" stroke-width="7" stroke-linecap="round"/><text id="calDay" x="80" y="98" text-anchor="middle" font-family="Georgia" font-weight="bold" font-size="42" fill="#315d46">—</text><circle cx="62" cy="113" r="3" fill="#315d46"/><circle cx="98" cy="113" r="3" fill="#315d46"/><path d="M74 113q6 7 12 0" fill="none" stroke="#315d46" stroke-width="2.5" stroke-linecap="round"/></g><path d="M137 19l3 9 9 3-9 3-3 9-3-9-9-3 9-3z" fill="#efbf66"/></svg>`,
  profile: `<svg viewBox="0 0 160 150" aria-hidden="true"><ellipse cx="80" cy="137" rx="52" ry="6" fill="#263b28" opacity=".13"/><g transform="rotate(-9 80 75)"><rect x="32" y="18" width="96" height="112" rx="12" fill="#397451" stroke="#245039" stroke-width="3"/><rect x="41" y="26" width="78" height="96" rx="8" fill="none" stroke="#d5ed9e" stroke-dasharray="4 4"/><circle cx="80" cy="73" r="25" fill="#d7efa9"/><path d="M80 91Q44 66 91 52Q111 75 80 91" fill="#81ba65" stroke="#397451" stroke-width="2"/><circle cx="75" cy="73" r="2.6" fill="#244b34"/><circle cx="87" cy="73" r="2.6" fill="#244b34"/><path d="M76 80Q81 85 86 80" fill="none" stroke="#244b34" stroke-width="2"/><text x="80" y="109" text-anchor="middle" fill="#ecf7cf" font-size="9" letter-spacing="1.2">EXPLORER</text></g><circle cx="128" cy="109" r="18" fill="#f4cd83" stroke="#bf9551" stroke-width="2"/><path d="M120 109l5 5 10-11" stroke="#705529" fill="none" stroke-width="3" stroke-linecap="round"/></svg>`,
  users: `<svg viewBox="0 0 160 150" aria-hidden="true"><ellipse cx="80" cy="137" rx="55" ry="6" fill="#263b28" opacity=".13"/><g fill="#9bc886" stroke="#3e7754" stroke-width="2.5"><path d="M48 117Q5 91 34 64Q55 48 70 74Q86 96 48 117"/><path d="M112 117Q75 91 91 74Q106 48 126 64Q155 91 112 117" fill="#d9d0ee" stroke="#8276a2"/><path d="M80 115Q26 80 58 39Q80 19 105 39Q139 80 80 115" fill="#c2e486"/></g><ellipse cx="81" cy="40" rx="29" ry="7" fill="#b98b55"/><path d="M63 38Q62 10 80 10Q98 10 100 38" fill="#ebbd81"/><circle cx="67" cy="70" r="5" fill="#244b34"/><circle cx="94" cy="70" r="5" fill="#244b34"/><circle cx="58" cy="81" r="5" fill="#edb6a0"/><circle cx="102" cy="81" r="5" fill="#edb6a0"/><path d="M72 81Q80 91 88 81" fill="none" stroke="#244b34" stroke-width="3" stroke-linecap="round"/></svg>`
};
const workspaceCopy = {
  packing: ['PACKING PAL','Ready for the road?','Your backpack fills as your checklist is saved.'],
  budget: ['SAVINGS BUDDY','Set a travel target','Compare your planned budget, not real spending.'],
  calendar: ['LITTLE COUNTDOWN','Pick your adventure day','Choose a date in the calendar below.'],
  profile: ['EXPLORER PASSPORT','Your travel identity','Keep your profile and password up to date.'],
  users: ['EXPLORER CLUB','Meet the community','Search and review accounts with read-only access.']
};
const widgetCss = `:host{display:block;min-width:0;width:100%;color:#224b35;font:500 13px/1.45 system-ui,sans-serif;box-sizing:border-box}*{box-sizing:border-box}.buddy{display:grid;grid-template-columns:124px minmax(0,1fr);gap:14px;align-items:center;border:1px solid #d0dfb8;border-radius:22px;padding:13px 17px;background:linear-gradient(130deg,#fffdf1,#e9f2d2);box-shadow:0 4px 0 #132f2520;min-width:0}.budget{background:linear-gradient(130deg,#fff5e7,#fbe3ea);border-color:#e5c5c6}.calendar{background:linear-gradient(130deg,#f6fbec,#dcefe6)}.users{background:linear-gradient(130deg,#fbf3ff,#e8eedb)}.profile{background:linear-gradient(130deg,#fff9e7,#e6f2d6)}.art{width:100%;max-width:160px;justify-self:center;position:relative}.art svg{display:block;width:100%;height:auto;overflow:visible}.copy{min-width:0}.tag{font-size:10px;letter-spacing:1.3px;font-weight:800;color:#526d47}.heading{font-family:Georgia,serif;font-weight:800;font-size:clamp(17px,2vw,23px);line-height:1.12;margin:4px 0 7px;color:#224b35}.detail{margin:4px 0;color:#395440;overflow-wrap:anywhere}.pill{display:inline-block;border-radius:999px;background:#fffaf0;color:#234b35;padding:5px 9px;font-weight:750;max-width:100%;overflow-wrap:anywhere;border:1px solid #d1dcb9}.button{margin-top:8px;min-height:35px;padding:6px 12px;border:1px solid #96b18c;border-radius:12px;background:#fffef7;color:#224b35;font:700 12px system-ui;cursor:pointer}.button:hover{background:#dcebc4}.button:focus-visible,input:focus-visible{outline:3px solid #99631d;outline-offset:3px}.range{display:block;width:100%;accent-color:#387b50;cursor:pointer;margin:7px 0}.label{font-size:11px;font-weight:700;display:block;margin-top:6px}.bar{height:9px;border-radius:10px;overflow:hidden;background:#d6e4c1;margin-top:8px}.fill{height:100%;width:0;background:#43864f;border-radius:10px;transition:width .4s ease}.spark{position:absolute;inset:0;pointer-events:none;opacity:0;background:radial-gradient(circle at 17% 24%,#db9b3a 0 3px,transparent 4px),radial-gradient(circle at 87% 20%,#90b948 0 4px,transparent 5px),radial-gradient(circle at 12% 80%,#d88f9f 0 3px,transparent 4px),radial-gradient(circle at 90% 80%,#db9b3a 0 3px,transparent 4px)}.celebrate .spark{animation:ge7-spark .8s ease-out}.celebrate svg{animation:ge7-hop .55s ease-in-out}.budget #coin{animation:ge7-coin 2.6s ease-in-out infinite}.packing #bagFill{transition:y .4s,height .4s}.small{font-size:11px}.tips{padding-top:7px;color:#395440;font-size:12px}.tips[hidden]{display:none}@keyframes ge7-hop{0%,100%{transform:translateY(0)}35%{transform:translateY(-13px) rotate(-6deg)}70%{transform:translateY(0) rotate(4deg)}}@keyframes ge7-spark{20%{opacity:1;transform:scale(.7)}90%{opacity:0;transform:scale(1.3)}}@keyframes ge7-coin{0%,100%{transform:translateY(0)}50%{transform:translateY(7px)}}@media(max-width:460px){.buddy{grid-template-columns:85px minmax(0,1fr);padding:10px;gap:9px}.heading{font-size:17px}}@media(prefers-reduced-motion:reduce){*,*::before,*::after{animation:none!important;transition:none!important}}`;
const money = new Intl.NumberFormat('id-ID',{style:'currency',currency:'IDR',maximumFractionDigits:0});
function buildWorkspaceBuddy(kind) {
  return class extends HTMLElement {
    connectedCallback() {
      if (!this.shadowRoot) this.build();
      this.root = this.closest('.ge7-workspace');
      if (!this.root) return;
      this.observer = new MutationObserver(() => this.queue());
      this.observer.observe(this.root,{childList:true,subtree:true,characterData:true,attributes:true,attributeFilter:['aria-label','aria-pressed','class']});
      this.queue();
    }
    disconnectedCallback() {this.observer?.disconnect();cancelAnimationFrame(this.frame);this.frame=0;}
    build() {
      const shadow = this.attachShadow({mode:'open'});
      const [tag,heading,description] = workspaceCopy[kind];
      const extra = kind==='budget' ? '<label class="label" for="limit">My planning limit</label><input class="range" id="limit" type="range" min="0" max="10000000" step="500000" value="10000000"><div class="bar" aria-hidden="true"><div class="fill"></div></div><div class="detail small" id="result" aria-live="polite"></div>' : kind==='profile' ? '<button class="button" type="button" aria-expanded="false">Travel care tips</button><div class="tips" hidden>Use a unique password, keep your profile current, and never share login details.</div>' : kind==='users' ? '<button class="button" type="button" aria-pressed="false">Compact table</button>' : '<div class="bar" aria-hidden="true"><div class="fill"></div></div>';
      // Static strings above are developer-owned; user data is only inserted as textContent.
      shadow.innerHTML = `<style>${widgetCss}</style><section class="buddy ${kind}" aria-label="${heading}"><div class="art">${workspaceArt[kind]}<span class="spark"></span></div><div class="copy"><div class="tag">${tag}</div><div class="heading">${heading}</div><p class="detail">${description}</p><span class="pill" id="status" aria-live="polite">${kind==='profile'?'Adventure starts with you':'Loading workspace...'}</span>${extra}</div></section>`;
      this.$ = selector => shadow.querySelector(selector);
      this.$('.range')?.addEventListener('input',()=>{this.touched=true;this.updateBudget();this.animate();});
      if(kind==='profile') this.$('.button').addEventListener('click',()=>{const tips=this.$('.tips');tips.hidden=!tips.hidden;this.$('.button').setAttribute('aria-expanded',String(!tips.hidden));this.animate();});
      if(kind==='users') this.$('.button').addEventListener('click',()=>{const compact=this.root.classList.toggle('ge7-compact');this.$('.button').setAttribute('aria-pressed',String(compact));this.$('.button').textContent=compact?'Comfortable table':'Compact table';this.animate();});
    }
    queue(){if(this.frame)return;this.frame=requestAnimationFrame(()=>{this.frame=0;this.update();});}
    animate(){const b=this.$('.buddy');b.classList.remove('celebrate');void b.offsetWidth;b.classList.add('celebrate');}
    status(value){if(this.$('#status').textContent!==value)this.$('#status').textContent=value;}
    fill(value){const el=this.$('.fill');if(el)el.style.width=`${Math.max(0,Math.min(100,value))}%`;}
    updateBudget(){
      const value=this.root.querySelector('.ge-stat-grid .ge-stat-value')?.textContent.trim();
      if(!value || !/Rp\s*[\d.]+(?:,\d+)?/i.test(value)){this.status('No estimate available');this.$('#result').textContent='Choose a travel style to load estimates.';this.$('.range').disabled=true;this.fill(0);return;}
      const amount=Number(value.replace(/[^\d,.]/g,'').replace(/\./g,'').replace(',','.'));
      if(!Number.isFinite(amount))return;
      const range=this.$('.range');range.disabled=false;range.max=String(Math.min(Number.MAX_SAFE_INTEGER,Math.max(10000000,Math.ceil(amount*1.5/500000)*500000,Number(range.value))));
      if(!this.touched && this.lastAmount!==amount)range.value=String(Math.max(1000000,Math.ceil(amount/1000000)*1000000));
      this.lastAmount=amount;const limit=Number(range.value);const remaining=limit-amount;
      this.status(`Target: ${money.format(limit)}`);this.fill(limit?amount/limit*100:amount?100:0);
      this.$('#result').textContent=remaining>=0?`Room in plan: ${money.format(remaining)}`:`Over target by ${money.format(-remaining)}`;
      this.$('#pigMouth').setAttribute('d',remaining>=0?'M72 117Q80 122 88 117':'M72 121Q80 113 88 121');
    }
    update(){
      if(kind==='budget'){this.updateBudget();return;}
      if(kind==='packing'){
        const text=this.root.querySelector('.ge-packing-count')?.textContent||'';
        const match=text.match(/(\d+)\s*\/\s*(\d+)\s*packed/i);
        if(!match){this.status('Choose a journey');this.fill(0);this.$('#bagFill').setAttribute('height','0');this.$('#bagFill').setAttribute('y','132');this.lastProgress=undefined;return;}
        const done=Number(match[1]),total=Number(match[2]),pct=total?Math.min(100,100*done/total):0;
        const key=`${done}/${total}`;const journey=this.root.querySelector('.ge-packing-head h3')?.textContent||'';
        if(this.lastJourney===journey && this.lastProgress!==undefined && this.lastProgress!==key && total>0 && done===total)this.animate();
        this.lastJourney=journey;this.lastProgress=key;
        this.status(total===0?'No items to pack':done===total?'All packed! Travel ready!':`${done} of ${total} packed · ${Math.round(pct)}%`);
        this.fill(pct);const height=95*pct/100;this.$('#bagFill').setAttribute('height',String(height));this.$('#bagFill').setAttribute('y',String(132-height));
      } else if(kind==='calendar'){
        const selected=this.root.querySelector('.ge-calendar-selected');const label=selected?.getAttribute('aria-label')||'';const day=selected?.textContent.trim()||'—';
        this.$('#calDay').textContent=day;this.status(label||'Select a date');this.fill(selected?.classList.contains('ge-calendar-has-trip')?100:0);
        if(this.lastDate && label!==this.lastDate)this.animate();this.lastDate=label;
      } else if(kind==='users'){
        const text=Array.from(this.root.querySelectorAll('.ge-muted-text')).map(el=>el.textContent.trim()).find(s=>/^\d+ accounts? shown$/i.test(s));
        const count=text?Number.parseInt(text,10):null;this.status(text||'Read-only directory');
        const small=count!==null&&count<=4; if(this.root.classList.contains('ge7-small-directory')!==small)this.root.classList.toggle('ge7-small-directory',small);
      }
    }
  };
}
for(const kind of Object.keys(workspaceCopy)){const tag=`ge7-${kind}-widget`;if(!customElements.get(tag))customElements.define(tag,buildWorkspaceBuddy(kind));}
