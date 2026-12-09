package defpackage;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class v17 {
    public final qv4 a;
    public final ArrayList b;
    public final HashMap c;
    public final ArrayList d;
    public final BitSet e;
    public final BitSet f;
    public HashMap g;
    public bod h;
    public boolean i;
    public int j;
    public s04 k;
    public bo1 l;

    /* JADX WARN: Multi-variable type inference failed */
    public v17(qv4 qv4Var) {
        this.a = qv4Var;
        ArrayList arrayList = new ArrayList((ArrayList) qv4Var.q);
        arrayList.add(new xr0((byte) 1));
        arrayList.add(new xr0((byte) 2));
        arrayList.add(new xr0((byte) 3));
        int i = 0;
        arrayList.add(new xr0(0 == true ? 1 : 0));
        arrayList.add(new xr0((byte) 4));
        this.b = arrayList;
        ArrayList arrayList2 = (ArrayList) qv4Var.t;
        HashMap map = new HashMap();
        Object[] objArr = {new wi0('*'), new wi0('_')};
        ArrayList arrayList3 = new ArrayList(2);
        for (int i2 = 0; i2 < 2; i2++) {
            Object obj = objArr[i2];
            Objects.requireNonNull(obj);
            arrayList3.add(obj);
        }
        b(Collections.unmodifiableList(arrayList3), map);
        b(arrayList2, map);
        this.c = map;
        ArrayList arrayList4 = new ArrayList((ArrayList) qv4Var.u);
        arrayList4.add(new ua3());
        this.d = arrayList4;
        HashSet hashSet = (HashSet) qv4Var.v;
        BitSet bitSet = new BitSet();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            bitSet.set(((Character) it.next()).charValue());
        }
        bitSet.set(33);
        this.f = bitSet;
        Set setKeySet = this.c.keySet();
        ArrayList arrayList5 = this.b;
        BitSet bitSet2 = (BitSet) bitSet.clone();
        Iterator it2 = setKeySet.iterator();
        while (it2.hasNext()) {
            bitSet2.set(((Character) it2.next()).charValue());
        }
        int size = arrayList5.size();
        while (i < size) {
            Object obj2 = arrayList5.get(i);
            i++;
            Iterator it3 = ((xr0) obj2).a().iterator();
            while (it3.hasNext()) {
                bitSet2.set(((Character) it3.next()).charValue());
            }
        }
        bitSet2.set(91);
        bitSet2.set(93);
        bitSet2.set(33);
        bitSet2.set(10);
        this.e = bitSet2;
    }

    public static void a(char c, t04 t04Var, HashMap map) {
        if (((t04) map.put(Character.valueOf(c), t04Var)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    public static void b(List list, HashMap map) {
        m4g m4gVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            t04 t04Var = (t04) it.next();
            char cD = t04Var.d();
            char cB = t04Var.b();
            if (cD == cB) {
                t04 t04Var2 = (t04) map.get(Character.valueOf(cD));
                if (t04Var2 == null || t04Var2.d() != t04Var2.b()) {
                    a(cD, t04Var, map);
                } else {
                    if (t04Var2 instanceof m4g) {
                        m4gVar = (m4g) t04Var2;
                    } else {
                        m4g m4gVar2 = new m4g(cD);
                        m4gVar2.e(t04Var2);
                        m4gVar = m4gVar2;
                    }
                    m4gVar.e(t04Var);
                    map.put(Character.valueOf(cD), m4gVar);
                }
            } else {
                a(cD, t04Var, map);
                a(cB, t04Var, map);
            }
        }
    }

    public static wyg i(vc0 vc0Var) {
        wyg wygVar = new wyg(vc0Var.d());
        wygVar.g(vc0Var.e());
        return wygVar;
    }

    public final void c(xba xbaVar) {
        xba xbaVar2 = xbaVar.b;
        if (xbaVar2 == null) {
            return;
        }
        xba xbaVar3 = xbaVar.c;
        wyg wygVar = null;
        wyg wygVar2 = null;
        int length = 0;
        while (xbaVar2 != null) {
            if (xbaVar2 instanceof wyg) {
                wygVar2 = (wyg) xbaVar2;
                if (wygVar == null) {
                    wygVar = wygVar2;
                }
                length = wygVar2.g.length() + length;
            } else {
                d(wygVar, wygVar2, length);
                c(xbaVar2);
                wygVar = null;
                wygVar2 = null;
                length = 0;
            }
            if (xbaVar2 == xbaVar3) {
                break;
            } else {
                xbaVar2 = xbaVar2.e;
            }
        }
        d(wygVar, wygVar2, length);
    }

    public final void d(wyg wygVar, wyg wygVar2, int i) {
        htb htbVar;
        if (wygVar == null || wygVar2 == null || wygVar == wygVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append(wygVar.g);
        if (this.i) {
            htbVar = new htb();
            htbVar.c(wygVar.d());
        } else {
            htbVar = null;
        }
        xba xbaVar = wygVar.e;
        xba xbaVar2 = wygVar2.e;
        while (xbaVar != xbaVar2) {
            sb.append(((wyg) xbaVar).g);
            if (htbVar != null) {
                htbVar.c(xbaVar.d());
            }
            xba xbaVar3 = xbaVar.e;
            xbaVar.i();
            xbaVar = xbaVar3;
        }
        wygVar.g = sb.toString();
        if (htbVar != null) {
            List list = htbVar.b;
            if (list == null) {
                list = Collections.EMPTY_LIST;
            }
            wygVar.g(list);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0281  */
    /* JADX WARN: Code duplicated, block: B:103:0x0289  */
    /* JADX WARN: Code duplicated, block: B:105:0x028c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0294  */
    /* JADX WARN: Code duplicated, block: B:110:0x0297 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:114:0x029f  */
    /* JADX WARN: Code duplicated, block: B:116:0x02a2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:120:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:123:0x02af  */
    /* JADX WARN: Code duplicated, block: B:124:0x02b1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:129:0x02ba A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:132:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:133:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:134:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:137:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:139:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:142:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:146:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:147:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:149:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:153:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:182:0x03d2 A[PHI: r7
      0x03d2: PHI (r7v7 char) = (r7v6 char), (r7v13 char), (r7v14 char) binds: [B:177:0x03c9, B:179:0x03cd, B:181:0x03d1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:184:0x03db  */
    /* JADX WARN: Code duplicated, block: B:186:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:192:0x040a  */
    /* JADX WARN: Code duplicated, block: B:204:0x0460  */
    /* JADX WARN: Code duplicated, block: B:217:0x0480  */
    /* JADX WARN: Code duplicated, block: B:290:0x0161 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:291:0x01a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:292:0x022f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0119  */
    /* JADX WARN: Code duplicated, block: B:42:0x0137  */
    /* JADX WARN: Code duplicated, block: B:44:0x0145  */
    /* JADX WARN: Code duplicated, block: B:47:0x0155  */
    /* JADX WARN: Code duplicated, block: B:55:0x01a3 A[LOOP:5: B:45:0x014f->B:55:0x01a3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:58:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:60:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:62:0x01cd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x01df  */
    /* JADX WARN: Code duplicated, block: B:66:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:72:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:73:0x0205  */
    /* JADX WARN: Code duplicated, block: B:76:0x0219 A[LOOP:6: B:74:0x020f->B:76:0x0219, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x0235  */
    /* JADX WARN: Code duplicated, block: B:81:0x0243  */
    /* JADX WARN: Code duplicated, block: B:83:0x024a  */
    /* JADX WARN: Code duplicated, block: B:85:0x0258  */
    /* JADX WARN: Code duplicated, block: B:86:0x025d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0268  */
    /* JADX WARN: Code duplicated, block: B:90:0x026b  */
    /* JADX WARN: Code duplicated, block: B:93:0x0273  */
    /* JADX WARN: Code duplicated, block: B:95:0x0276  */
    /* JADX WARN: Code duplicated, block: B:98:0x027e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v33 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r2v30, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r4v12, types: [int] */
    /* JADX WARN: Type inference failed for: r4v20, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v49 */
    /* JADX WARN: Type inference failed for: r6v50 */
    /* JADX WARN: Type inference failed for: r6v51 */
    /* JADX WARN: Type inference failed for: r6v52 */
    /* JADX WARN: Type inference failed for: r6v53 */
    /* JADX WARN: Type inference failed for: r7v12, types: [int] */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v47, types: [int] */
    /* JADX WARN: Type inference failed for: r7v53, types: [u17] */
    /* JADX WARN: Type inference failed for: r7v55 */
    /* JADX WARN: Type inference failed for: r7v66 */
    public final void e(vc0 vc0Var, xba xbaVar) {
        byte b;
        ?? r4;
        ?? UnmodifiableList;
        List listUnmodifiableList;
        String strD;
        String strB;
        j27 j27Var;
        String strB2;
        String str;
        ?? r2;
        qv4 qv4Var;
        xba xbaVar2;
        xba xbaVarI;
        xfl xflVarA;
        wpc wpcVar;
        List list;
        t04 t04Var;
        Object objUnmodifiableList;
        bod bodVar;
        int i;
        int codePoint;
        wpc wpcVarK;
        ArrayList arrayList;
        boolean zH;
        bod bodVar2;
        int i2;
        ?? r7;
        ?? r10;
        ?? r11;
        ?? r5;
        ?? r12;
        ?? r6;
        ?? r8;
        ?? r9;
        ?? r13;
        ?? r14;
        ?? r15;
        char cCharAt;
        boolean zIsHighSurrogate;
        ?? r16;
        char cCharAt2;
        ?? u17Var;
        s04 s04Var;
        s04 s04Var2;
        char cCharAt3;
        boolean zIsLowSurrogate;
        char cCharAt4;
        wpc wpcVarK2;
        Iterator it;
        oj8 oj8VarA;
        xba xbaVar3;
        q17 yr0Var;
        this.h = new bod(vc0Var.b);
        ?? r3 = 1;
        this.i = !vc0Var.e().isEmpty();
        byte b2 = 0;
        this.j = 0;
        j27 j27Var2 = null;
        this.k = null;
        this.l = null;
        HashMap map = new HashMap();
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            xr0 xr0Var = (xr0) obj;
            switch (xr0Var.a) {
                case 0:
                    yr0Var = new yr0();
                    break;
                case 1:
                    yr0Var = new l31();
                    break;
                case 2:
                    yr0Var = new m31();
                    break;
                case 3:
                    yr0Var = new js4();
                    break;
                default:
                    yr0Var = new yl6();
                    break;
            }
            Iterator it2 = xr0Var.a().iterator();
            while (it2.hasNext()) {
                ((List) map.computeIfAbsent((Character) it2.next(), new t17(b2))).add(yr0Var);
            }
        }
        this.g = map;
        while (true) {
            char cJ = this.h.j();
            if (cJ != 0) {
                int codePoint2 = 10;
                if (cJ != '\n') {
                    if (cJ == '[') {
                        wpc wpcVarK3 = this.h.k();
                        this.h.g();
                        wpc wpcVarK4 = this.h.k();
                        wyg wygVarI = i(this.h.c(wpcVarK3, wpcVarK4));
                        bo1 bo1Var = this.l;
                        bo1 bo1Var2 = new bo1(null, null, wygVarI, wpcVarK3, wpcVarK4, bo1Var, this.k);
                        if (bo1Var != null) {
                            bo1Var.i = true;
                        }
                        this.l = bo1Var2;
                        ArrayList arrayList3 = new ArrayList(1);
                        Object obj2 = new Object[]{wygVarI}[0];
                        Objects.requireNonNull(obj2);
                        arrayList3.add(obj2);
                        listUnmodifiableList = Collections.unmodifiableList(arrayList3);
                    } else if (cJ != ']') {
                        if (this.f.get(cJ)) {
                            wpc wpcVarK5 = this.h.k();
                            wpc wpcVarK6 = this.h.k();
                            this.h.g();
                            wpc wpcVarK7 = this.h.k();
                            if (this.h.h('[')) {
                                wpc wpcVarK8 = this.h.k();
                                wyg wygVarI2 = i(this.h.c(wpcVarK6, wpcVarK7));
                                wyg wygVarI3 = i(this.h.c(wpcVarK7, wpcVarK8));
                                bo1 bo1Var3 = this.l;
                                bo1 bo1Var4 = new bo1(wygVarI2, wpcVarK6, wygVarI3, wpcVarK7, wpcVarK8, bo1Var3, this.k);
                                if (bo1Var3 != null) {
                                    bo1Var3.i = r3;
                                }
                                this.l = bo1Var4;
                                Object[] objArr = {wygVarI2, wygVarI3};
                                ArrayList arrayList4 = new ArrayList(2);
                                for (int i4 = b2; i4 < 2; i4++) {
                                    Object obj3 = objArr[i4];
                                    Objects.requireNonNull(obj3);
                                    arrayList4.add(obj3);
                                }
                                objUnmodifiableList = Collections.unmodifiableList(arrayList4);
                            } else {
                                objUnmodifiableList = j27Var2;
                            }
                            if (objUnmodifiableList == null) {
                                this.h.l(wpcVarK5);
                                if (this.e.get(cJ)) {
                                    list = (List) this.g.get(Character.valueOf(cJ));
                                    if (list != null) {
                                        wpcVarK2 = this.h.k();
                                        it = list.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                oj8VarA = ((q17) it.next()).a(this);
                                                if (oj8VarA != null) {
                                                    xbaVar3 = (xba) oj8VarA.t;
                                                    this.h.l((wpc) oj8VarA.u);
                                                    if (this.i && xbaVar3.d().isEmpty()) {
                                                        bod bodVar3 = this.h;
                                                        xbaVar3.g(bodVar3.c(wpcVarK2, bodVar3.k()).e());
                                                    }
                                                    ArrayList arrayList5 = new ArrayList((int) r3);
                                                    Object obj4 = new Object[]{xbaVar3}[b2];
                                                    Objects.requireNonNull(obj4);
                                                    arrayList5.add(obj4);
                                                    objUnmodifiableList = Collections.unmodifiableList(arrayList5);
                                                } else {
                                                    this.h.l(wpcVarK2);
                                                }
                                            } else {
                                                t04Var = (t04) this.c.get(Character.valueOf(cJ));
                                                if (t04Var == null) {
                                                    Object[] objArr2 = {f()};
                                                    ArrayList arrayList6 = new ArrayList((int) r3);
                                                    Object obj5 = objArr2[b2];
                                                    Objects.requireNonNull(obj5);
                                                    arrayList6.add(obj5);
                                                    objUnmodifiableList = Collections.unmodifiableList(arrayList6);
                                                } else {
                                                    bodVar = this.h;
                                                    i = bodVar.c;
                                                    if (i > 0) {
                                                        int i5 = i - 1;
                                                        cCharAt3 = bodVar.d.a.charAt(i5);
                                                        zIsLowSurrogate = Character.isLowSurrogate(cCharAt3);
                                                        codePoint = cCharAt3;
                                                        codePoint = cCharAt3;
                                                        if (zIsLowSurrogate && i5 > 0) {
                                                            cCharAt4 = bodVar.d.a.charAt(i - 2);
                                                            codePoint = cCharAt3;
                                                            if (Character.isHighSurrogate(cCharAt4)) {
                                                                codePoint = Character.toCodePoint(cCharAt4, cCharAt3);
                                                            }
                                                        }
                                                    } else if (bodVar.b > 0) {
                                                        codePoint = 10;
                                                    } else {
                                                        codePoint = b2;
                                                    }
                                                    wpcVarK = this.h.k();
                                                    if (this.h.f(cJ) < t04Var.c()) {
                                                        this.h.l(wpcVarK);
                                                        u17Var = j27Var2;
                                                    } else {
                                                        arrayList = new ArrayList();
                                                        this.h.l(wpcVarK);
                                                        while (true) {
                                                            zH = this.h.h(cJ);
                                                            bodVar2 = this.h;
                                                            if (zH) {
                                                                arrayList.add(i(bodVar2.c(wpcVarK, bodVar2.k())));
                                                                wpcVarK = this.h.k();
                                                            } else {
                                                                i2 = bodVar2.c;
                                                                if (i2 < bodVar2.e) {
                                                                    cCharAt = bodVar2.d.a.charAt(i2);
                                                                    zIsHighSurrogate = Character.isHighSurrogate(cCharAt);
                                                                    codePoint2 = cCharAt;
                                                                    if (zIsHighSurrogate) {
                                                                        r16 = bodVar2.c + r3;
                                                                        codePoint2 = cCharAt;
                                                                        if (r16 < bodVar2.e) {
                                                                            cCharAt2 = bodVar2.d.a.charAt(r16);
                                                                            codePoint2 = cCharAt;
                                                                            if (Character.isLowSurrogate(cCharAt2)) {
                                                                                codePoint2 = Character.toCodePoint(cCharAt, cCharAt2);
                                                                            }
                                                                        }
                                                                    }
                                                                } else if (bodVar2.b >= bodVar2.a.size() - r3) {
                                                                    codePoint2 = b2;
                                                                }
                                                                if (codePoint != 0 || jz1.H(codePoint)) {
                                                                    r7 = r3;
                                                                } else {
                                                                    r7 = b2;
                                                                }
                                                                if (codePoint != 0 || jz1.I(codePoint)) {
                                                                    r10 = r3;
                                                                } else {
                                                                    r10 = b2;
                                                                }
                                                                if (codePoint2 != 0 || jz1.H(codePoint2)) {
                                                                    r11 = r3;
                                                                } else {
                                                                    r11 = b2;
                                                                }
                                                                if (codePoint2 != 0 || jz1.I(codePoint2)) {
                                                                    r5 = r3;
                                                                } else {
                                                                    r5 = b2;
                                                                }
                                                                if (r5 == 0 || (r11 != 0 && r10 == 0 && r7 == 0)) {
                                                                    r12 = b2;
                                                                } else {
                                                                    r12 = r3;
                                                                }
                                                                if (r10 == 0 || (r7 != 0 && r5 == 0 && r11 == 0)) {
                                                                    r6 = b2;
                                                                } else {
                                                                    r6 = r3;
                                                                }
                                                                if (cJ == '_') {
                                                                    if (r12 != 0 || (r6 != 0 && r7 == 0)) {
                                                                        r15 = b2;
                                                                    } else {
                                                                        r15 = r3;
                                                                    }
                                                                    if (r6 != 0 || (r12 != 0 && r11 == 0)) {
                                                                        r14 = b2;
                                                                        r13 = r15;
                                                                    } else {
                                                                        r14 = r3;
                                                                        r13 = r15;
                                                                    }
                                                                } else {
                                                                    if (r12 == 0 && cJ == t04Var.d()) {
                                                                        r8 = r3;
                                                                    } else {
                                                                        r8 = b2;
                                                                    }
                                                                    if (r6 == 0 && cJ == t04Var.b()) {
                                                                        r9 = r3;
                                                                    } else {
                                                                        r9 = b2;
                                                                    }
                                                                    r13 = r8;
                                                                    r14 = r9;
                                                                }
                                                                u17Var = new u17(arrayList, (boolean) r13, (boolean) r14);
                                                            }
                                                        }
                                                    }
                                                    if (u17Var == 0) {
                                                        objUnmodifiableList = j27Var2;
                                                    } else {
                                                        ArrayList arrayList7 = (ArrayList) u17Var.c;
                                                        s04Var = new s04(arrayList7, cJ, u17Var.b, u17Var.a, this.k);
                                                        this.k = s04Var;
                                                        s04Var2 = s04Var.f;
                                                        if (s04Var2 != null) {
                                                            s04Var2.g = s04Var;
                                                        }
                                                        objUnmodifiableList = arrayList7;
                                                    }
                                                    if (objUnmodifiableList == null) {
                                                        Object[] objArr3 = {f()};
                                                        ArrayList arrayList8 = new ArrayList((int) r3);
                                                        Object obj6 = objArr3[b2];
                                                        Objects.requireNonNull(obj6);
                                                        arrayList8.add(obj6);
                                                        objUnmodifiableList = Collections.unmodifiableList(arrayList8);
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        t04Var = (t04) this.c.get(Character.valueOf(cJ));
                                        if (t04Var == null) {
                                            Object[] objArr4 = {f()};
                                            ArrayList arrayList9 = new ArrayList((int) r3);
                                            Object obj7 = objArr4[b2];
                                            Objects.requireNonNull(obj7);
                                            arrayList9.add(obj7);
                                            objUnmodifiableList = Collections.unmodifiableList(arrayList9);
                                        } else {
                                            bodVar = this.h;
                                            i = bodVar.c;
                                            if (i > 0) {
                                                int i6 = i - 1;
                                                cCharAt3 = bodVar.d.a.charAt(i6);
                                                zIsLowSurrogate = Character.isLowSurrogate(cCharAt3);
                                                codePoint = cCharAt3;
                                                codePoint = cCharAt3;
                                                if (zIsLowSurrogate) {
                                                    cCharAt4 = bodVar.d.a.charAt(i - 2);
                                                    codePoint = cCharAt3;
                                                    if (Character.isHighSurrogate(cCharAt4)) {
                                                        codePoint = Character.toCodePoint(cCharAt4, cCharAt3);
                                                    }
                                                }
                                            } else if (bodVar.b > 0) {
                                                codePoint = 10;
                                            } else {
                                                codePoint = b2;
                                            }
                                            wpcVarK = this.h.k();
                                            if (this.h.f(cJ) < t04Var.c()) {
                                                this.h.l(wpcVarK);
                                                u17Var = j27Var2;
                                            } else {
                                                arrayList = new ArrayList();
                                                this.h.l(wpcVarK);
                                                while (true) {
                                                    zH = this.h.h(cJ);
                                                    bodVar2 = this.h;
                                                    if (zH) {
                                                        arrayList.add(i(bodVar2.c(wpcVarK, bodVar2.k())));
                                                        wpcVarK = this.h.k();
                                                    } else {
                                                        i2 = bodVar2.c;
                                                        if (i2 < bodVar2.e) {
                                                            cCharAt = bodVar2.d.a.charAt(i2);
                                                            zIsHighSurrogate = Character.isHighSurrogate(cCharAt);
                                                            codePoint2 = cCharAt;
                                                            if (zIsHighSurrogate) {
                                                                r16 = bodVar2.c + r3;
                                                                codePoint2 = cCharAt;
                                                                if (r16 < bodVar2.e) {
                                                                    cCharAt2 = bodVar2.d.a.charAt(r16);
                                                                    codePoint2 = cCharAt;
                                                                    if (Character.isLowSurrogate(cCharAt2)) {
                                                                        codePoint2 = Character.toCodePoint(cCharAt, cCharAt2);
                                                                    }
                                                                }
                                                            }
                                                        } else if (bodVar2.b >= bodVar2.a.size() - r3) {
                                                            codePoint2 = b2;
                                                        }
                                                        if (codePoint != 0) {
                                                            r7 = r3;
                                                        } else {
                                                            r7 = r3;
                                                        }
                                                        if (codePoint != 0) {
                                                            r10 = r3;
                                                        } else {
                                                            r10 = r3;
                                                        }
                                                        if (codePoint2 != 0) {
                                                            r11 = r3;
                                                        } else {
                                                            r11 = r3;
                                                        }
                                                        if (codePoint2 != 0) {
                                                            r5 = r3;
                                                        } else {
                                                            r5 = r3;
                                                        }
                                                        if (r5 == 0) {
                                                            r12 = b2;
                                                        } else {
                                                            r12 = b2;
                                                        }
                                                        if (r10 == 0) {
                                                            r6 = b2;
                                                        } else {
                                                            r6 = b2;
                                                        }
                                                        if (cJ == '_') {
                                                            if (r12 != 0) {
                                                                r15 = b2;
                                                            } else {
                                                                r15 = b2;
                                                            }
                                                            if (r6 != 0) {
                                                                r14 = b2;
                                                                r13 = r15;
                                                            } else {
                                                                r14 = b2;
                                                                r13 = r15;
                                                            }
                                                        } else {
                                                            if (r12 == 0) {
                                                                r8 = b2;
                                                            } else {
                                                                r8 = b2;
                                                            }
                                                            if (r6 == 0) {
                                                                r9 = b2;
                                                            } else {
                                                                r9 = b2;
                                                            }
                                                            r13 = r8;
                                                            r14 = r9;
                                                        }
                                                        u17Var = new u17(arrayList, (boolean) r13, (boolean) r14);
                                                    }
                                                }
                                            }
                                            if (u17Var == 0) {
                                                objUnmodifiableList = j27Var2;
                                            } else {
                                                ArrayList arrayList10 = (ArrayList) u17Var.c;
                                                s04Var = new s04(arrayList10, cJ, u17Var.b, u17Var.a, this.k);
                                                this.k = s04Var;
                                                s04Var2 = s04Var.f;
                                                if (s04Var2 != null) {
                                                    s04Var2.g = s04Var;
                                                }
                                                objUnmodifiableList = arrayList10;
                                            }
                                            if (objUnmodifiableList == null) {
                                                Object[] objArr5 = {f()};
                                                ArrayList arrayList11 = new ArrayList((int) r3);
                                                Object obj8 = objArr5[b2];
                                                Objects.requireNonNull(obj8);
                                                arrayList11.add(obj8);
                                                objUnmodifiableList = Collections.unmodifiableList(arrayList11);
                                            }
                                        }
                                    }
                                } else {
                                    Object[] objArr6 = {f()};
                                    ArrayList arrayList12 = new ArrayList((int) r3);
                                    Object obj9 = objArr6[b2];
                                    Objects.requireNonNull(obj9);
                                    arrayList12.add(obj9);
                                    objUnmodifiableList = Collections.unmodifiableList(arrayList12);
                                }
                            }
                        } else if (this.e.get(cJ)) {
                            Object[] objArr7 = {f()};
                            ArrayList arrayList13 = new ArrayList((int) r3);
                            Object obj10 = objArr7[b2];
                            Objects.requireNonNull(obj10);
                            arrayList13.add(obj10);
                            objUnmodifiableList = Collections.unmodifiableList(arrayList13);
                        } else {
                            list = (List) this.g.get(Character.valueOf(cJ));
                            if (list != null) {
                                wpcVarK2 = this.h.k();
                                it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        oj8VarA = ((q17) it.next()).a(this);
                                        if (oj8VarA != null) {
                                            xbaVar3 = (xba) oj8VarA.t;
                                            this.h.l((wpc) oj8VarA.u);
                                            if (this.i) {
                                                bod bodVar4 = this.h;
                                                xbaVar3.g(bodVar4.c(wpcVarK2, bodVar4.k()).e());
                                            }
                                            ArrayList arrayList14 = new ArrayList((int) r3);
                                            Object obj11 = new Object[]{xbaVar3}[b2];
                                            Objects.requireNonNull(obj11);
                                            arrayList14.add(obj11);
                                            objUnmodifiableList = Collections.unmodifiableList(arrayList14);
                                        } else {
                                            this.h.l(wpcVarK2);
                                        }
                                    } else {
                                        t04Var = (t04) this.c.get(Character.valueOf(cJ));
                                        if (t04Var == null) {
                                            Object[] objArr8 = {f()};
                                            ArrayList arrayList15 = new ArrayList((int) r3);
                                            Object obj12 = objArr8[b2];
                                            Objects.requireNonNull(obj12);
                                            arrayList15.add(obj12);
                                            objUnmodifiableList = Collections.unmodifiableList(arrayList15);
                                        } else {
                                            bodVar = this.h;
                                            i = bodVar.c;
                                            if (i > 0) {
                                                int i7 = i - 1;
                                                cCharAt3 = bodVar.d.a.charAt(i7);
                                                zIsLowSurrogate = Character.isLowSurrogate(cCharAt3);
                                                codePoint = cCharAt3;
                                                codePoint = cCharAt3;
                                                if (zIsLowSurrogate) {
                                                    cCharAt4 = bodVar.d.a.charAt(i - 2);
                                                    codePoint = cCharAt3;
                                                    if (Character.isHighSurrogate(cCharAt4)) {
                                                        codePoint = Character.toCodePoint(cCharAt4, cCharAt3);
                                                    }
                                                }
                                            } else if (bodVar.b > 0) {
                                                codePoint = 10;
                                            } else {
                                                codePoint = b2;
                                            }
                                            wpcVarK = this.h.k();
                                            if (this.h.f(cJ) < t04Var.c()) {
                                                this.h.l(wpcVarK);
                                                u17Var = j27Var2;
                                            } else {
                                                arrayList = new ArrayList();
                                                this.h.l(wpcVarK);
                                                while (true) {
                                                    zH = this.h.h(cJ);
                                                    bodVar2 = this.h;
                                                    if (zH) {
                                                        arrayList.add(i(bodVar2.c(wpcVarK, bodVar2.k())));
                                                        wpcVarK = this.h.k();
                                                    } else {
                                                        i2 = bodVar2.c;
                                                        if (i2 < bodVar2.e) {
                                                            cCharAt = bodVar2.d.a.charAt(i2);
                                                            zIsHighSurrogate = Character.isHighSurrogate(cCharAt);
                                                            codePoint2 = cCharAt;
                                                            if (zIsHighSurrogate) {
                                                                r16 = bodVar2.c + r3;
                                                                codePoint2 = cCharAt;
                                                                if (r16 < bodVar2.e) {
                                                                    cCharAt2 = bodVar2.d.a.charAt(r16);
                                                                    codePoint2 = cCharAt;
                                                                    if (Character.isLowSurrogate(cCharAt2)) {
                                                                        codePoint2 = Character.toCodePoint(cCharAt, cCharAt2);
                                                                    }
                                                                }
                                                            }
                                                        } else if (bodVar2.b >= bodVar2.a.size() - r3) {
                                                            codePoint2 = b2;
                                                        }
                                                        if (codePoint != 0) {
                                                            r7 = r3;
                                                        } else {
                                                            r7 = r3;
                                                        }
                                                        if (codePoint != 0) {
                                                            r10 = r3;
                                                        } else {
                                                            r10 = r3;
                                                        }
                                                        if (codePoint2 != 0) {
                                                            r11 = r3;
                                                        } else {
                                                            r11 = r3;
                                                        }
                                                        if (codePoint2 != 0) {
                                                            r5 = r3;
                                                        } else {
                                                            r5 = r3;
                                                        }
                                                        if (r5 == 0) {
                                                            r12 = b2;
                                                        } else {
                                                            r12 = b2;
                                                        }
                                                        if (r10 == 0) {
                                                            r6 = b2;
                                                        } else {
                                                            r6 = b2;
                                                        }
                                                        if (cJ == '_') {
                                                            if (r12 != 0) {
                                                                r15 = b2;
                                                            } else {
                                                                r15 = b2;
                                                            }
                                                            if (r6 != 0) {
                                                                r14 = b2;
                                                                r13 = r15;
                                                            } else {
                                                                r14 = b2;
                                                                r13 = r15;
                                                            }
                                                        } else {
                                                            if (r12 == 0) {
                                                                r8 = b2;
                                                            } else {
                                                                r8 = b2;
                                                            }
                                                            if (r6 == 0) {
                                                                r9 = b2;
                                                            } else {
                                                                r9 = b2;
                                                            }
                                                            r13 = r8;
                                                            r14 = r9;
                                                        }
                                                        u17Var = new u17(arrayList, (boolean) r13, (boolean) r14);
                                                    }
                                                }
                                            }
                                            if (u17Var == 0) {
                                                objUnmodifiableList = j27Var2;
                                            } else {
                                                ArrayList arrayList16 = (ArrayList) u17Var.c;
                                                s04Var = new s04(arrayList16, cJ, u17Var.b, u17Var.a, this.k);
                                                this.k = s04Var;
                                                s04Var2 = s04Var.f;
                                                if (s04Var2 != null) {
                                                    s04Var2.g = s04Var;
                                                }
                                                objUnmodifiableList = arrayList16;
                                            }
                                            if (objUnmodifiableList == null) {
                                                Object[] objArr9 = {f()};
                                                ArrayList arrayList17 = new ArrayList((int) r3);
                                                Object obj13 = objArr9[b2];
                                                Objects.requireNonNull(obj13);
                                                arrayList17.add(obj13);
                                                objUnmodifiableList = Collections.unmodifiableList(arrayList17);
                                            }
                                        }
                                    }
                                }
                            } else {
                                t04Var = (t04) this.c.get(Character.valueOf(cJ));
                                if (t04Var == null) {
                                    Object[] objArr10 = {f()};
                                    ArrayList arrayList18 = new ArrayList((int) r3);
                                    Object obj14 = objArr10[b2];
                                    Objects.requireNonNull(obj14);
                                    arrayList18.add(obj14);
                                    objUnmodifiableList = Collections.unmodifiableList(arrayList18);
                                } else {
                                    bodVar = this.h;
                                    i = bodVar.c;
                                    if (i > 0) {
                                        int i8 = i - 1;
                                        cCharAt3 = bodVar.d.a.charAt(i8);
                                        zIsLowSurrogate = Character.isLowSurrogate(cCharAt3);
                                        codePoint = cCharAt3;
                                        codePoint = cCharAt3;
                                        if (zIsLowSurrogate) {
                                            cCharAt4 = bodVar.d.a.charAt(i - 2);
                                            codePoint = cCharAt3;
                                            if (Character.isHighSurrogate(cCharAt4)) {
                                                codePoint = Character.toCodePoint(cCharAt4, cCharAt3);
                                            }
                                        }
                                    } else if (bodVar.b > 0) {
                                        codePoint = 10;
                                    } else {
                                        codePoint = b2;
                                    }
                                    wpcVarK = this.h.k();
                                    if (this.h.f(cJ) < t04Var.c()) {
                                        this.h.l(wpcVarK);
                                        u17Var = j27Var2;
                                    } else {
                                        arrayList = new ArrayList();
                                        this.h.l(wpcVarK);
                                        while (true) {
                                            zH = this.h.h(cJ);
                                            bodVar2 = this.h;
                                            if (zH) {
                                                arrayList.add(i(bodVar2.c(wpcVarK, bodVar2.k())));
                                                wpcVarK = this.h.k();
                                            } else {
                                                i2 = bodVar2.c;
                                                if (i2 < bodVar2.e) {
                                                    cCharAt = bodVar2.d.a.charAt(i2);
                                                    zIsHighSurrogate = Character.isHighSurrogate(cCharAt);
                                                    codePoint2 = cCharAt;
                                                    if (zIsHighSurrogate) {
                                                        r16 = bodVar2.c + r3;
                                                        codePoint2 = cCharAt;
                                                        if (r16 < bodVar2.e) {
                                                            cCharAt2 = bodVar2.d.a.charAt(r16);
                                                            codePoint2 = cCharAt;
                                                            if (Character.isLowSurrogate(cCharAt2)) {
                                                                codePoint2 = Character.toCodePoint(cCharAt, cCharAt2);
                                                            }
                                                        }
                                                    }
                                                } else if (bodVar2.b >= bodVar2.a.size() - r3) {
                                                    codePoint2 = b2;
                                                }
                                                if (codePoint != 0) {
                                                    r7 = r3;
                                                } else {
                                                    r7 = r3;
                                                }
                                                if (codePoint != 0) {
                                                    r10 = r3;
                                                } else {
                                                    r10 = r3;
                                                }
                                                if (codePoint2 != 0) {
                                                    r11 = r3;
                                                } else {
                                                    r11 = r3;
                                                }
                                                if (codePoint2 != 0) {
                                                    r5 = r3;
                                                } else {
                                                    r5 = r3;
                                                }
                                                if (r5 == 0) {
                                                    r12 = b2;
                                                } else {
                                                    r12 = b2;
                                                }
                                                if (r10 == 0) {
                                                    r6 = b2;
                                                } else {
                                                    r6 = b2;
                                                }
                                                if (cJ == '_') {
                                                    if (r12 != 0) {
                                                        r15 = b2;
                                                    } else {
                                                        r15 = b2;
                                                    }
                                                    if (r6 != 0) {
                                                        r14 = b2;
                                                        r13 = r15;
                                                    } else {
                                                        r14 = b2;
                                                        r13 = r15;
                                                    }
                                                } else {
                                                    if (r12 == 0) {
                                                        r8 = b2;
                                                    } else {
                                                        r8 = b2;
                                                    }
                                                    if (r6 == 0) {
                                                        r9 = b2;
                                                    } else {
                                                        r9 = b2;
                                                    }
                                                    r13 = r8;
                                                    r14 = r9;
                                                }
                                                u17Var = new u17(arrayList, (boolean) r13, (boolean) r14);
                                            }
                                        }
                                    }
                                    if (u17Var == 0) {
                                        objUnmodifiableList = j27Var2;
                                    } else {
                                        ArrayList arrayList19 = (ArrayList) u17Var.c;
                                        s04Var = new s04(arrayList19, cJ, u17Var.b, u17Var.a, this.k);
                                        this.k = s04Var;
                                        s04Var2 = s04Var.f;
                                        if (s04Var2 != null) {
                                            s04Var2.g = s04Var;
                                        }
                                        objUnmodifiableList = arrayList19;
                                    }
                                    if (objUnmodifiableList == null) {
                                        Object[] objArr11 = {f()};
                                        ArrayList arrayList110 = new ArrayList((int) r3);
                                        Object obj15 = objArr11[b2];
                                        Objects.requireNonNull(obj15);
                                        arrayList110.add(obj15);
                                        objUnmodifiableList = Collections.unmodifiableList(arrayList110);
                                    }
                                }
                            }
                        }
                        b = b2;
                        r4 = r3;
                        UnmodifiableList = objUnmodifiableList;
                    } else {
                        wpc wpcVarK9 = this.h.k();
                        this.h.g();
                        wpc wpcVarK10 = this.h.k();
                        bo1 bo1Var5 = this.l;
                        if (bo1Var5 == null) {
                            xbaVarI = i(this.h.c(wpcVarK9, wpcVarK10));
                        } else if (bo1Var5.h) {
                            bod bodVar5 = this.h;
                            wpc wpcVar2 = bo1Var5.e;
                            wyg wygVar = bo1Var5.c;
                            wyg wygVar2 = bo1Var5.a;
                            String strD2 = bodVar5.c(wpcVar2, wpcVarK9).d();
                            wpc wpcVarK11 = this.h.k();
                            bod bodVar6 = this.h;
                            if (bodVar6.h('(')) {
                                bodVar6.m();
                                char cJ2 = bodVar6.j();
                                wpc wpcVarK12 = bodVar6.k();
                                if (yg7.S(bodVar6)) {
                                    if (cJ2 == '<') {
                                        ?? D = bodVar6.c(wpcVarK12, bodVar6.k()).d();
                                        strD = D.substring(r3, D.length() - r3);
                                    } else {
                                        strD = bodVar6.c(wpcVarK12, bodVar6.k()).d();
                                    }
                                    strB = ky4.b(strD);
                                } else {
                                    strB = null;
                                }
                                if (strB == null) {
                                    j27Var = null;
                                } else {
                                    if (bodVar6.m() >= r3) {
                                        wpc wpcVarK13 = bodVar6.k();
                                        if (bodVar6.d()) {
                                            char cJ3 = bodVar6.j();
                                            char c = '\"';
                                            if (cJ3 != '\"') {
                                                c = '\'';
                                                if (cJ3 == '\'') {
                                                    bodVar6.g();
                                                    if (yg7.U(bodVar6, c) || !bodVar6.d()) {
                                                        strB2 = null;
                                                    } else {
                                                        bodVar6.g();
                                                        ?? D2 = bodVar6.c(wpcVarK13, bodVar6.k()).d();
                                                        strB2 = ky4.b(D2.substring(r3, D2.length() - r3));
                                                    }
                                                } else if (cJ3 == '(') {
                                                    c = ')';
                                                    bodVar6.g();
                                                    if (yg7.U(bodVar6, c)) {
                                                        strB2 = null;
                                                    } else {
                                                        strB2 = null;
                                                    }
                                                } else {
                                                    strB2 = null;
                                                }
                                            } else {
                                                bodVar6.g();
                                                if (yg7.U(bodVar6, c)) {
                                                    strB2 = null;
                                                } else {
                                                    strB2 = null;
                                                }
                                            }
                                        } else {
                                            strB2 = null;
                                        }
                                        bodVar6.m();
                                    } else {
                                        strB2 = null;
                                    }
                                    if (bodVar6.h(')')) {
                                        j27Var = new j27((Object) strB, (Object) strB2, (byte) 14);
                                    } else {
                                        j27Var = null;
                                    }
                                }
                            } else {
                                j27Var = j27Var2;
                            }
                            if (j27Var != null) {
                                qv4Var = new qv4(bo1Var5.a, strD2, (String) null, (String) j27Var.t, (String) j27Var.u);
                            } else {
                                this.h.l(wpcVarK11);
                                bod bodVar7 = this.h;
                                if (bodVar7.h('[')) {
                                    wpc wpcVarK14 = bodVar7.k();
                                    if (yg7.T(bodVar7)) {
                                        wpc wpcVarK15 = bodVar7.k();
                                        if (bodVar7.h(']')) {
                                            String strD3 = bodVar7.c(wpcVarK14, wpcVarK15).d();
                                            if (strD3.length() > 999) {
                                                str = null;
                                            } else {
                                                str = strD3;
                                            }
                                        } else {
                                            str = null;
                                        }
                                    } else {
                                        str = null;
                                    }
                                } else {
                                    str = null;
                                }
                                if (str == null) {
                                    this.h.l(wpcVarK11);
                                } else {
                                    if (!str.isEmpty()) {
                                        r2 = 0;
                                    }
                                    if (bo1Var5.i || r2 == 0 || wygVar2 != null) {
                                        qv4Var = new qv4(bo1Var5.a, strD2, str, (String) null, (String) null);
                                    } else {
                                        qv4Var = null;
                                    }
                                }
                                r2 = r3;
                                if (bo1Var5.i) {
                                    qv4Var = new qv4(bo1Var5.a, strD2, str, (String) null, (String) null);
                                } else {
                                    qv4Var = new qv4(bo1Var5.a, strD2, str, (String) null, (String) null);
                                }
                            }
                            if (qv4Var != null) {
                                wpc wpcVarK16 = this.h.k();
                                ArrayList arrayList20 = this.d;
                                int size2 = arrayList20.size();
                                int i9 = 0;
                                while (true) {
                                    if (i9 < size2) {
                                        Object obj16 = arrayList20.get(i9);
                                        i9++;
                                        bod bodVar8 = this.h;
                                        ((ua3) obj16).getClass();
                                        String str2 = (String) qv4Var.u;
                                        if (str2 != null) {
                                            xflVarA = ua3.a(qv4Var, bodVar8, str2, (String) qv4Var.v);
                                        } else {
                                            String str3 = (String) qv4Var.t;
                                            if (str3 == null || str3.isEmpty()) {
                                                str3 = (String) qv4Var.q;
                                            }
                                            gz3 gz3Var = (gz3) ((hz3) this.a.w).b.get(uv7.class);
                                            uv7 uv7Var = (uv7) (gz3Var == null ? null : gz3Var.a.get(ky4.a(str3)));
                                            xflVarA = uv7Var != null ? ua3.a(qv4Var, bodVar8, uv7Var.h, uv7Var.i) : null;
                                        }
                                        if (xflVarA == null) {
                                            this.h.l(wpcVarK16);
                                        } else {
                                            xbaVar2 = (xba) xflVarA.c;
                                            wpc wpcVar3 = (wpc) xflVarA.d;
                                            boolean z = xflVarA.b;
                                            this.h.l(wpcVar3);
                                            xba xbaVar4 = wygVar.e;
                                            while (xbaVar4 != null) {
                                                xba xbaVar5 = xbaVar4.e;
                                                xbaVar2.c(xbaVar4);
                                                xbaVar4 = xbaVar5;
                                            }
                                            if (this.i) {
                                                if (!z || (wpcVar = bo1Var5.b) == null) {
                                                    wpcVar = bo1Var5.d;
                                                }
                                                bod bodVar9 = this.h;
                                                xbaVar2.g(bodVar9.c(wpcVar, bodVar9.k()).e());
                                            }
                                            g(bo1Var5.g);
                                            c(xbaVar2);
                                            if (z && wygVar2 != null) {
                                                wygVar2.i();
                                            }
                                            wygVar.i();
                                            bo1 bo1Var6 = this.l.f;
                                            this.l = bo1Var6;
                                            if (wygVar2 == null) {
                                                while (bo1Var6 != null) {
                                                    if (bo1Var6.a == null) {
                                                        bo1Var6.h = false;
                                                    }
                                                    bo1Var6 = bo1Var6.f;
                                                }
                                            }
                                        }
                                    } else {
                                        xbaVar2 = null;
                                    }
                                }
                            } else {
                                xbaVar2 = null;
                            }
                            if (xbaVar2 != null) {
                                xbaVarI = xbaVar2;
                            } else {
                                this.h.l(wpcVarK10);
                                this.l = this.l.f;
                                xbaVarI = i(this.h.c(wpcVarK9, wpcVarK10));
                            }
                        } else {
                            this.l = bo1Var5.f;
                            xbaVarI = i(this.h.c(wpcVarK9, wpcVarK10));
                        }
                        ArrayList arrayList21 = new ArrayList(1);
                        Object obj17 = new Object[]{xbaVarI}[0];
                        Objects.requireNonNull(obj17);
                        arrayList21.add(obj17);
                        listUnmodifiableList = Collections.unmodifiableList(arrayList21);
                    }
                    r4 = 1;
                    b = 0;
                    UnmodifiableList = listUnmodifiableList;
                } else {
                    this.h.g();
                    Object n76Var = this.j >= 2 ? new n76() : new d1g();
                    r4 = 1;
                    ArrayList arrayList22 = new ArrayList(1);
                    b = 0;
                    Object obj18 = new Object[]{n76Var}[0];
                    Objects.requireNonNull(obj18);
                    arrayList22.add(obj18);
                    UnmodifiableList = Collections.unmodifiableList(arrayList22);
                }
            } else {
                b = b2;
                r4 = r3;
                UnmodifiableList = 0;
            }
            if (UnmodifiableList == 0) {
                g(null);
                c(xbaVar);
                return;
            }
            Iterator it3 = UnmodifiableList.iterator();
            while (it3.hasNext()) {
                xbaVar.c((xba) it3.next());
            }
            r3 = r4;
            j27Var2 = null;
            b2 = b;
        }
    }

    public final wyg f() {
        char cJ;
        wpc wpcVarK = this.h.k();
        this.h.g();
        while (true) {
            cJ = this.h.j();
            if (cJ == 0 || this.e.get(cJ)) {
                break;
            }
            this.h.g();
        }
        bod bodVar = this.h;
        vc0 vc0VarC = bodVar.c(wpcVarK, bodVar.k());
        String strD = vc0VarC.d();
        if (cJ == '\n') {
            int length = strD.length() - 1;
            while (true) {
                if (length < 0) {
                    length = -1;
                    break;
                }
                if (strD.charAt(length) != ' ') {
                    break;
                }
                length--;
            }
            int i = length + 1;
            this.j = strD.length() - i;
            strD = strD.substring(0, i);
        } else if (cJ == 0) {
            strD = strD.substring(0, jz1.S(strD.length() - 1, 0, strD) + 1);
        }
        wyg wygVar = new wyg(strD);
        wygVar.g(vc0VarC.e());
        return wygVar;
    }

    public final void g(s04 s04Var) {
        boolean z;
        HashMap map = new HashMap();
        s04 s04Var2 = this.k;
        while (s04Var2 != null) {
            s04 s04Var3 = s04Var2.f;
            if (s04Var3 == s04Var) {
                break;
            } else {
                s04Var2 = s04Var3;
            }
        }
        while (s04Var2 != null) {
            ArrayList arrayList = s04Var2.a;
            char c = s04Var2.b;
            t04 t04Var = (t04) this.c.get(Character.valueOf(c));
            if (!s04Var2.e || t04Var == null) {
                s04Var2 = s04Var2.g;
            } else {
                char cD = t04Var.d();
                s04 s04Var4 = s04Var2;
                int iA = 0;
                boolean z2 = false;
                while (true) {
                    s04Var4 = s04Var4.f;
                    if (s04Var4 == null || s04Var4 == s04Var || s04Var4 == map.get(Character.valueOf(c))) {
                        z = false;
                        break;
                    }
                    if (s04Var4.d && s04Var4.b == cD) {
                        iA = t04Var.a(s04Var4, s04Var2);
                        if (iA > 0) {
                            z = true;
                            z2 = true;
                            break;
                        }
                        z2 = true;
                    }
                }
                if (z) {
                    for (int i = 0; i < iA; i++) {
                        ArrayList arrayList2 = s04Var4.a;
                        ((wyg) arrayList2.remove(arrayList2.size() - 1)).i();
                    }
                    for (int i2 = 0; i2 < iA; i2++) {
                        ((wyg) arrayList.remove(0)).i();
                    }
                    s04 s04Var5 = s04Var2.f;
                    while (s04Var5 != null && s04Var5 != s04Var4) {
                        s04 s04Var6 = s04Var5.f;
                        h(s04Var5);
                        s04Var5 = s04Var6;
                    }
                    if (s04Var4.a.size() == 0) {
                        h(s04Var4);
                    }
                    if (arrayList.size() == 0) {
                        s04 s04Var7 = s04Var2.g;
                        h(s04Var2);
                        s04Var2 = s04Var7;
                    }
                } else {
                    if (!z2) {
                        map.put(Character.valueOf(c), s04Var2.f);
                        if (!s04Var2.d) {
                            h(s04Var2);
                        }
                    }
                    s04Var2 = s04Var2.g;
                }
            }
        }
        while (true) {
            s04 s04Var8 = this.k;
            if (s04Var8 == null || s04Var8 == s04Var) {
                return;
            } else {
                h(s04Var8);
            }
        }
    }

    public final void h(s04 s04Var) {
        s04 s04Var2 = s04Var.f;
        if (s04Var2 != null) {
            s04Var2.g = s04Var.g;
        }
        s04 s04Var3 = s04Var.g;
        if (s04Var3 == null) {
            this.k = s04Var2;
        } else {
            s04Var3.f = s04Var2;
        }
    }
}
