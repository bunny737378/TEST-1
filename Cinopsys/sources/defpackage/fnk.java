package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public final class fnk implements Iterable, dsk, frk {
    public final TreeMap q;
    public final TreeMap t;

    public fnk(List list) {
        this();
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                u(i, (dsk) list.get(i));
            }
        }
    }

    @Override // defpackage.dsk
    public final Boolean b() {
        return Boolean.TRUE;
    }

    @Override // defpackage.dsk
    public final Iterator d() {
        return new tlk(this, this.q.keySet().iterator(), this.t.keySet().iterator());
    }

    @Override // defpackage.dsk
    public final Double e() {
        TreeMap treeMap = this.q;
        if (treeMap.size() == 1) {
            return t(0).e();
        }
        return treeMap.size() <= 0 ? Double.valueOf(0.0d) : Double.valueOf(Double.NaN);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fnk)) {
            return false;
        }
        fnk fnkVar = (fnk) obj;
        if (s() != fnkVar.s()) {
            return false;
        }
        TreeMap treeMap = this.q;
        if (treeMap.isEmpty()) {
            return fnkVar.q.isEmpty();
        }
        for (int iIntValue = ((Integer) treeMap.firstKey()).intValue(); iIntValue <= ((Integer) treeMap.lastKey()).intValue(); iIntValue++) {
            if (!t(iIntValue).equals(fnkVar.t(iIntValue))) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.dsk
    public final String f() {
        return x(",");
    }

    public final int hashCode() {
        return this.q.hashCode() * 31;
    }

    @Override // defpackage.frk
    public final dsk i(String str) {
        dsk dskVar;
        if ("length".equals(str)) {
            return new cpk(Double.valueOf(s()));
        }
        return (!m(str) || (dskVar = (dsk) this.t.get(str)) == null) ? dsk.i : dskVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new gvf(this);
    }

    @Override // defpackage.frk
    public final void k(String str, dsk dskVar) {
        TreeMap treeMap = this.t;
        if (dskVar == null) {
            treeMap.remove(str);
        } else {
            treeMap.put(str, dskVar);
        }
    }

    @Override // defpackage.frk
    public final boolean m(String str) {
        return "length".equals(str) || this.t.containsKey(str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0204  */
    /* JADX WARN: Code duplicated, block: B:102:0x020e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0213  */
    /* JADX WARN: Code duplicated, block: B:106:0x0237  */
    /* JADX WARN: Code duplicated, block: B:107:0x023d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0248  */
    /* JADX WARN: Code duplicated, block: B:112:0x0267  */
    /* JADX WARN: Code duplicated, block: B:113:0x026d  */
    /* JADX WARN: Code duplicated, block: B:117:0x027c A[LOOP:2: B:115:0x0277->B:117:0x027c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:119:0x028b  */
    /* JADX WARN: Code duplicated, block: B:121:0x0291  */
    /* JADX WARN: Code duplicated, block: B:123:0x029b  */
    /* JADX WARN: Code duplicated, block: B:125:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:127:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:129:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:131:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:134:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:137:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:139:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:141:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:143:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:145:0x0310  */
    /* JADX WARN: Code duplicated, block: B:146:0x0314  */
    /* JADX WARN: Code duplicated, block: B:147:0x031a  */
    /* JADX WARN: Code duplicated, block: B:150:0x0331 A[LOOP:3: B:149:0x032f->B:150:0x0331, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:152:0x0341  */
    /* JADX WARN: Code duplicated, block: B:154:0x0347  */
    /* JADX WARN: Code duplicated, block: B:156:0x035e  */
    /* JADX WARN: Code duplicated, block: B:158:0x0364  */
    /* JADX WARN: Code duplicated, block: B:161:0x0370  */
    /* JADX WARN: Code duplicated, block: B:169:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:170:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:172:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:174:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:176:0x03cd A[LOOP:5: B:175:0x03cb->B:176:0x03cd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:179:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:181:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:183:0x0406  */
    /* JADX WARN: Code duplicated, block: B:185:0x0409  */
    /* JADX WARN: Code duplicated, block: B:187:0x040f  */
    /* JADX WARN: Code duplicated, block: B:192:0x042b  */
    /* JADX WARN: Code duplicated, block: B:193:0x042e  */
    /* JADX WARN: Code duplicated, block: B:196:0x043a  */
    /* JADX WARN: Code duplicated, block: B:198:0x0442  */
    /* JADX WARN: Code duplicated, block: B:200:0x044c  */
    /* JADX WARN: Code duplicated, block: B:202:0x0456  */
    /* JADX WARN: Code duplicated, block: B:204:0x045e  */
    /* JADX WARN: Code duplicated, block: B:206:0x0475  */
    /* JADX WARN: Code duplicated, block: B:208:0x047b  */
    /* JADX WARN: Code duplicated, block: B:210:0x0481  */
    /* JADX WARN: Code duplicated, block: B:212:0x0489  */
    /* JADX WARN: Code duplicated, block: B:214:0x048e  */
    /* JADX WARN: Code duplicated, block: B:216:0x0496  */
    /* JADX WARN: Code duplicated, block: B:218:0x049c  */
    /* JADX WARN: Code duplicated, block: B:220:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:222:0x04bc A[LOOP:6: B:219:0x04a6->B:222:0x04bc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:227:0x04d9 A[LOOP:7: B:225:0x04d3->B:227:0x04d9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:231:0x04fd A[LOOP:8: B:229:0x04f7->B:231:0x04fd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:234:0x0522  */
    /* JADX WARN: Code duplicated, block: B:236:0x052a  */
    /* JADX WARN: Code duplicated, block: B:238:0x0534  */
    /* JADX WARN: Code duplicated, block: B:241:0x0552  */
    /* JADX WARN: Code duplicated, block: B:243:0x056e  */
    /* JADX WARN: Code duplicated, block: B:244:0x0576  */
    /* JADX WARN: Code duplicated, block: B:247:0x0586  */
    /* JADX WARN: Code duplicated, block: B:248:0x058d  */
    /* JADX WARN: Code duplicated, block: B:251:0x0592  */
    /* JADX WARN: Code duplicated, block: B:253:0x0598  */
    /* JADX WARN: Code duplicated, block: B:255:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:264:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:266:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:268:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:271:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:273:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:275:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:277:0x0602  */
    /* JADX WARN: Code duplicated, block: B:279:0x0608  */
    /* JADX WARN: Code duplicated, block: B:281:0x060e  */
    /* JADX WARN: Code duplicated, block: B:283:0x0630  */
    /* JADX WARN: Code duplicated, block: B:284:0x063b  */
    /* JADX WARN: Code duplicated, block: B:286:0x0641  */
    /* JADX WARN: Code duplicated, block: B:289:0x0655  */
    /* JADX WARN: Code duplicated, block: B:291:0x0673  */
    /* JADX WARN: Code duplicated, block: B:294:0x067c A[LOOP:10: B:292:0x0674->B:294:0x067c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:297:0x0694 A[LOOP:11: B:297:0x0694->B:313:0x06e6, LOOP_START, PHI: r9 r35
      0x0694: PHI (r9v3 int) = (r9v2 int), (r9v4 int) binds: [B:296:0x0692, B:313:0x06e6] A[DONT_GENERATE, DONT_INLINE]
      0x0694: PHI (r35v1 java.util.TreeMap) = (r35v0 java.util.TreeMap), (r35v4 java.util.TreeMap) binds: [B:296:0x0692, B:313:0x06e6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:299:0x069a  */
    /* JADX WARN: Code duplicated, block: B:301:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:303:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:305:0x06b4  */
    /* JADX WARN: Code duplicated, block: B:306:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:308:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:310:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:318:0x070c A[LOOP:13: B:318:0x070c->B:320:0x070f, LOOP_START, PHI: r0
      0x070c: PHI (r0v33 int) = (r0v32 int), (r0v34 int) binds: [B:288:0x0653, B:320:0x070f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:320:0x070f A[LOOP:13: B:318:0x070c->B:320:0x070f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:322:0x0721  */
    /* JADX WARN: Code duplicated, block: B:324:0x0729  */
    /* JADX WARN: Code duplicated, block: B:326:0x072f  */
    /* JADX WARN: Code duplicated, block: B:328:0x073a  */
    /* JADX WARN: Code duplicated, block: B:330:0x0750  */
    /* JADX WARN: Code duplicated, block: B:332:0x0756  */
    /* JADX WARN: Code duplicated, block: B:334:0x075c  */
    /* JADX WARN: Code duplicated, block: B:337:0x077a A[LOOP:14: B:335:0x0774->B:337:0x077a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:339:0x0791  */
    /* JADX WARN: Code duplicated, block: B:340:0x0796  */
    /* JADX WARN: Code duplicated, block: B:342:0x079e  */
    /* JADX WARN: Code duplicated, block: B:344:0x07aa  */
    /* JADX WARN: Code duplicated, block: B:346:0x07b1  */
    /* JADX WARN: Code duplicated, block: B:348:0x07c5  */
    /* JADX WARN: Code duplicated, block: B:353:0x07d9 A[LOOP:16: B:351:0x07d3->B:353:0x07d9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:357:0x07fc  */
    /* JADX WARN: Code duplicated, block: B:359:0x0804  */
    /* JADX WARN: Code duplicated, block: B:361:0x0814  */
    /* JADX WARN: Code duplicated, block: B:370:0x01ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:381:0x04c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:390:0x0705 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:391:0x06eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:396:0x06dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:400:0x07f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:401:0x07f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:402:0x07cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0128  */
    /* JADX WARN: Code duplicated, block: B:56:0x012e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0138  */
    /* JADX WARN: Code duplicated, block: B:61:0x0150  */
    /* JADX WARN: Code duplicated, block: B:63:0x0173  */
    /* JADX WARN: Code duplicated, block: B:65:0x0179  */
    /* JADX WARN: Code duplicated, block: B:67:0x017d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0185  */
    /* JADX WARN: Code duplicated, block: B:72:0x0190  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:82:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:89:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:91:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:96:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:98:0x01fe  */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x02d8, code lost:
    
        if (defpackage.c2i.L(r7, r2, (defpackage.csk) r0, java.lang.Boolean.FALSE, java.lang.Boolean.TRUE).s() != r7.s()) goto L167;
     */
    @Override // defpackage.dsk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.dsk o(java.lang.String r37, defpackage.gi r38, java.util.ArrayList r39) {
        /*
            Method dump skipped, instruction units count: 2158
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fnk.o(java.lang.String, gi, java.util.ArrayList):dsk");
    }

    @Override // defpackage.dsk
    public final dsk p() {
        fnk fnkVar = new fnk();
        for (Map.Entry entry : this.q.entrySet()) {
            boolean z = entry.getValue() instanceof frk;
            TreeMap treeMap = fnkVar.q;
            if (z) {
                treeMap.put((Integer) entry.getKey(), (dsk) entry.getValue());
            } else {
                treeMap.put((Integer) entry.getKey(), ((dsk) entry.getValue()).p());
            }
        }
        return fnkVar;
    }

    public final List q() {
        ArrayList arrayList = new ArrayList(s());
        for (int i = 0; i < s(); i++) {
            arrayList.add(t(i));
        }
        return arrayList;
    }

    public final Iterator r() {
        return this.q.keySet().iterator();
    }

    public final int s() {
        TreeMap treeMap = this.q;
        if (treeMap.isEmpty()) {
            return 0;
        }
        return ((Integer) treeMap.lastKey()).intValue() + 1;
    }

    public final dsk t(int i) {
        dsk dskVar;
        if (i < s()) {
            return (!v(i) || (dskVar = (dsk) this.q.get(Integer.valueOf(i))) == null) ? dsk.i : dskVar;
        }
        ds.l("Attempting to get element outside of current array");
        return null;
    }

    public final String toString() {
        return x(",");
    }

    public final void u(int i, dsk dskVar) {
        if (i > 32468) {
            ds.r("Array too large");
            return;
        }
        if (i < 0) {
            ds.l(bjb.s(new StringBuilder(String.valueOf(i).length() + 21), "Out of bounds index: ", i));
            return;
        }
        TreeMap treeMap = this.q;
        if (dskVar == null) {
            treeMap.remove(Integer.valueOf(i));
        } else {
            treeMap.put(Integer.valueOf(i), dskVar);
        }
    }

    public final boolean v(int i) {
        if (i >= 0) {
            TreeMap treeMap = this.q;
            if (i <= ((Integer) treeMap.lastKey()).intValue()) {
                return treeMap.containsKey(Integer.valueOf(i));
            }
        }
        ds.l(bjb.s(new StringBuilder(String.valueOf(i).length() + 21), "Out of bounds index: ", i));
        return false;
    }

    public final void w(int i) {
        TreeMap treeMap = this.q;
        int iIntValue = ((Integer) treeMap.lastKey()).intValue();
        if (i > iIntValue || i < 0) {
            return;
        }
        treeMap.remove(Integer.valueOf(i));
        if (i == iIntValue) {
            int i2 = i - 1;
            Integer numValueOf = Integer.valueOf(i2);
            if (treeMap.containsKey(numValueOf) || i2 < 0) {
                return;
            }
            treeMap.put(numValueOf, dsk.i);
            return;
        }
        while (true) {
            i++;
            if (i > ((Integer) treeMap.lastKey()).intValue()) {
                return;
            }
            Integer numValueOf2 = Integer.valueOf(i);
            dsk dskVar = (dsk) treeMap.get(numValueOf2);
            if (dskVar != null) {
                treeMap.put(Integer.valueOf(i - 1), dskVar);
                treeMap.remove(numValueOf2);
            }
        }
    }

    public final String x(String str) {
        String str2;
        StringBuilder sb = new StringBuilder();
        if (!this.q.isEmpty()) {
            int i = 0;
            while (true) {
                str2 = str == null ? "" : str;
                if (i >= s()) {
                    break;
                }
                dsk dskVarT = t(i);
                sb.append(str2);
                if (!(dskVarT instanceof osk) && !(dskVarT instanceof bsk)) {
                    sb.append(dskVarT.f());
                }
                i++;
            }
            sb.delete(0, str2.length());
        }
        return sb.toString();
    }

    public fnk() {
        this.q = new TreeMap();
        this.t = new TreeMap();
    }
}
