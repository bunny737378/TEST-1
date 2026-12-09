package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class ly0 implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ ly0(Serializable serializable, sg5 sg5Var, byte b) {
        this.q = b;
        this.u = serializable;
        this.t = sg5Var;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0197 A[EDGE_INSN: B:101:0x0197->B:53:0x0197 BREAK  A[LOOP:0: B:33:0x010d->B:52:0x0178], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0115  */
    /* JADX WARN: Code duplicated, block: B:39:0x0149  */
    /* JADX WARN: Code duplicated, block: B:42:0x014e  */
    /* JADX WARN: Code duplicated, block: B:43:0x015b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0167  */
    /* JADX WARN: Code duplicated, block: B:47:0x016a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0173  */
    /* JADX WARN: Code duplicated, block: B:51:0x0176  */
    /* JADX WARN: Code duplicated, block: B:56:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:58:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:59:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:62:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:63:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:66:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:67:0x0200  */
    /* JADX WARN: Code duplicated, block: B:72:0x020e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0211  */
    /* JADX WARN: Code duplicated, block: B:75:0x021e  */
    /* JADX WARN: Code duplicated, block: B:78:0x022c  */
    /* JADX WARN: Code duplicated, block: B:79:0x022f  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0235  */
    /* JADX WARN: Code duplicated, block: B:83:0x0238  */
    /* JADX WARN: Code duplicated, block: B:87:0x0265  */
    /* JADX WARN: Code duplicated, block: B:91:0x0275  */
    /* JADX WARN: Code duplicated, block: B:93:0x0281  */
    /* JADX WARN: Code duplicated, block: B:94:0x0283  */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x02b9, code lost:
    
        if (r14.m(r2, r3) == r10) goto L98;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object b(defpackage.ja3 r36, java.lang.Object r37) {
        /*
            Method dump skipped, instruction units count: 703
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ly0.b(ja3, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public final Object a(List list, ja3 ja3Var) {
        uya uyaVar;
        Object value;
        Object value2;
        pxa pxaVar;
        LinkedHashMap linkedHashMap;
        qza qzaVar = (qza) this.t;
        n5g n5gVar = qzaVar.L;
        if (ja3Var instanceof uya) {
            uyaVar = (uya) ja3Var;
            int i = uyaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                uyaVar.x = i - Integer.MIN_VALUE;
            } else {
                uyaVar = new uya(this, ja3Var);
            }
        } else {
            uyaVar = new uya(this, ja3Var);
        }
        Object objH = uyaVar.v;
        int i2 = uyaVar.x;
        ja3 ja3Var2 = null;
        if (i2 == 0) {
            d26.N(objH);
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, pxa.a((pxa) value, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, ayc.h0(list), null, null, null, false, false, null, false, null, null, null, false, null, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -1073741825, -1, 33554431)));
            if (!list.isEmpty()) {
                nma nmaVar = qzaVar.d;
                ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((za8) it.next()).b);
                }
                uyaVar.x = 1;
                objH = nmaVar.h(arrayList, 4, uyaVar);
                jc3 jc3Var = jc3.q;
                if (objH == jc3Var) {
                    return jc3Var;
                }
            }
            return woi.a;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(objH);
        Map map = (Map) objH;
        do {
            value2 = n5gVar.getValue();
            pxaVar = (pxa) value2;
            linkedHashMap = new LinkedHashMap(kk8.Q(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), ayc.h0((List) entry.getValue()));
            }
        } while (!n5gVar.i(value2, pxa.a(pxaVar, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, ayc.i0(linkedHashMap), null, null, false, false, null, false, null, null, null, false, null, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, Integer.MAX_VALUE, -1, 33554431)));
        i53.A((hc3) this.u, null, null, new nq6((byte) 24, ja3Var2, (Object) qzaVar, (Object) map), 3);
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0244  */
    /* JADX WARN: Code duplicated, block: B:120:0x0264  */
    /* JADX WARN: Code duplicated, block: B:122:0x0296  */
    /* JADX WARN: Code duplicated, block: B:123:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:126:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:130:0x030e  */
    /* JADX WARN: Code duplicated, block: B:132:0x0353  */
    /* JADX WARN: Code duplicated, block: B:135:0x0359  */
    /* JADX WARN: Code duplicated, block: B:136:0x035c  */
    /* JADX WARN: Code duplicated, block: B:139:0x0362  */
    /* JADX WARN: Code duplicated, block: B:140:0x0365  */
    /* JADX WARN: Code duplicated, block: B:143:0x036f  */
    /* JADX WARN: Code duplicated, block: B:144:0x0381  */
    /* JADX WARN: Code duplicated, block: B:147:0x038e  */
    /* JADX WARN: Code duplicated, block: B:151:0x03cf A[LOOP:2: B:150:0x03cd->B:151:0x03cf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:154:0x03f8 A[LOOP:3: B:153:0x03f6->B:154:0x03f8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:167:0x0473  */
    /* JADX WARN: Code duplicated, block: B:188:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:212:0x0538  */
    /* JADX WARN: Code duplicated, block: B:231:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:285:0x0663  */
    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Code duplicated, block: B:343:0x07ae  */
    /* JADX WARN: Code duplicated, block: B:378:0x0843  */
    /* JADX WARN: Code duplicated, block: B:406:0x08c7  */
    /* JADX WARN: Code duplicated, block: B:432:0x0946  */
    /* JADX WARN: Code duplicated, block: B:455:0x09a4  */
    /* JADX WARN: Code duplicated, block: B:475:0x09fa  */
    /* JADX WARN: Code duplicated, block: B:519:0x0b0a  */
    /* JADX WARN: Code duplicated, block: B:536:0x0b56  */
    /* JADX WARN: Code duplicated, block: B:559:0x0bc2  */
    /* JADX WARN: Code duplicated, block: B:577:0x02b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:580:0x038f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x012c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0188  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0454, code lost:
    
        if (r29.m(r9, r2) == r1) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:446:0x098c, code lost:
    
        if (r0.m(r2, r3) == r5) goto L447;
     */
    @Override // defpackage.sg5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(java.lang.Object r37, defpackage.ja3 r38) {
        /*
            Method dump skipped, instruction units count: 3140
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ly0.m(java.lang.Object, ja3):java.lang.Object");
    }

    public /* synthetic */ ly0(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }
}
