package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class hth {
    public final ydi a;
    public final ha7 b;
    public final ate c;
    public final wu4 d;

    public hth(ydi ydiVar, ha7 ha7Var, ate ateVar, wu4 wu4Var) {
        ydiVar.getClass();
        ha7Var.getClass();
        ateVar.getClass();
        wu4Var.getClass();
        this.a = ydiVar;
        this.b = ha7Var;
        this.c = ateVar;
        this.d = wu4Var;
        new ef8("TraktAirtimeGapFiller");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0069  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0046, code lost:
    
        if (r9 != r4) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008d, code lost:
    
        if (r9 == r4) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008f, code lost:
    
        return r4;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x008d -> B:28:0x0090). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.util.Set r8, defpackage.la3 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.eth
            if (r0 == 0) goto L13
            r0 = r9
            eth r0 = (defpackage.eth) r0
            int r1 = r0.B
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.B = r1
            goto L18
        L13:
            eth r0 = new eth
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.z
            int r1 = r0.B
            r2 = 2
            r3 = 1
            jc3 r4 = defpackage.jc3.q
            if (r1 == 0) goto L3d
            if (r1 == r3) goto L39
            if (r1 != r2) goto L32
            int r8 = r0.y
            int r1 = r0.x
            int r3 = r0.w
            java.util.Iterator r5 = r0.v
            defpackage.d26.N(r9)
            goto L90
        L32:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            r7 = 0
            return r7
        L39:
            defpackage.d26.N(r9)
            goto L48
        L3d:
            defpackage.d26.N(r9)
            r0.B = r3
            java.lang.Object r9 = r7.c(r8, r0)
            if (r9 == r4) goto L8f
        L48:
            java.util.Map r9 = (java.util.Map) r9
            boolean r8 = r9.isEmpty()
            if (r8 == 0) goto L56
            dth r7 = new dth
            r7.<init>()
            return r7
        L56:
            java.util.Set r8 = r9.entrySet()
            java.util.Iterator r8 = r8.iterator()
            r9 = 0
            r5 = r8
            r8 = r9
            r1 = r8
            r3 = r1
        L63:
            boolean r9 = r5.hasNext()
            if (r9 == 0) goto La3
            java.lang.Object r9 = r5.next()
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9
            java.lang.Object r6 = r9.getKey()
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r9 = r9.getValue()
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            r0.v = r5
            r0.w = r3
            r0.x = r1
            r0.y = r8
            r0.B = r2
            java.lang.Object r9 = r7.b(r9, r0, r6)
            if (r9 != r4) goto L90
        L8f:
            return r4
        L90:
            java.lang.Integer r9 = (java.lang.Integer) r9
            if (r9 != 0) goto L9b
            int r9 = r8 + 1
            defpackage.s06.k(r8)
            r8 = r9
            goto L63
        L9b:
            int r3 = r3 + 1
            int r9 = r9.intValue()
            int r1 = r1 + r9
            goto L63
        La3:
            dth r7 = new dth
            r7.<init>(r3, r1, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hth.a(java.util.Set, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:54:0x010a A[Catch: Exception -> 0x0177, CancellationException -> 0x017c, TryCatch #2 {CancellationException -> 0x017c, Exception -> 0x0177, blocks: (B:16:0x0043, B:66:0x015e, B:58:0x0122, B:60:0x0128, B:62:0x0132, B:52:0x0104, B:54:0x010a, B:57:0x0117, B:68:0x016e, B:21:0x0052, B:48:0x00f2, B:51:0x0100, B:24:0x005b, B:45:0x00c6, B:27:0x0064, B:33:0x0086, B:35:0x008e, B:37:0x0092, B:40:0x009a, B:42:0x00c0, B:30:0x006b), top: B:76:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0116  */
    /* JADX WARN: Code duplicated, block: B:57:0x0117 A[Catch: Exception -> 0x0177, CancellationException -> 0x017c, TryCatch #2 {CancellationException -> 0x017c, Exception -> 0x0177, blocks: (B:16:0x0043, B:66:0x015e, B:58:0x0122, B:60:0x0128, B:62:0x0132, B:52:0x0104, B:54:0x010a, B:57:0x0117, B:68:0x016e, B:21:0x0052, B:48:0x00f2, B:51:0x0100, B:24:0x005b, B:45:0x00c6, B:27:0x0064, B:33:0x0086, B:35:0x008e, B:37:0x0092, B:40:0x009a, B:42:0x00c0, B:30:0x006b), top: B:76:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0128 A[Catch: Exception -> 0x0177, CancellationException -> 0x017c, TryCatch #2 {CancellationException -> 0x017c, Exception -> 0x0177, blocks: (B:16:0x0043, B:66:0x015e, B:58:0x0122, B:60:0x0128, B:62:0x0132, B:52:0x0104, B:54:0x010a, B:57:0x0117, B:68:0x016e, B:21:0x0052, B:48:0x00f2, B:51:0x0100, B:24:0x005b, B:45:0x00c6, B:27:0x0064, B:33:0x0086, B:35:0x008e, B:37:0x0092, B:40:0x009a, B:42:0x00c0, B:30:0x006b), top: B:76:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0157  */
    /* JADX WARN: Code duplicated, block: B:68:0x016e A[Catch: Exception -> 0x0177, CancellationException -> 0x017c, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x017c, Exception -> 0x0177, blocks: (B:16:0x0043, B:66:0x015e, B:58:0x0122, B:60:0x0128, B:62:0x0132, B:52:0x0104, B:54:0x010a, B:57:0x0117, B:68:0x016e, B:21:0x0052, B:48:0x00f2, B:51:0x0100, B:24:0x005b, B:45:0x00c6, B:27:0x0064, B:33:0x0086, B:35:0x008e, B:37:0x0092, B:40:0x009a, B:42:0x00c0, B:30:0x006b), top: B:76:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0168 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:? A[LOOP:0: B:58:0x0122->B:82:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x0157 -> B:66:0x015e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:58:0x0122
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(int r23, defpackage.la3 r24, java.lang.String r25) {
        /*
            Method dump skipped, instruction units count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hth.b(int, la3, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:40:0x0108  */
    /* JADX WARN: Code duplicated, block: B:60:0x0159  */
    /* JADX WARN: Code duplicated, block: B:62:0x015c  */
    /* JADX WARN: Code duplicated, block: B:63:0x016f  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0172 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0106 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object c(Set set, la3 la3Var) {
        gth gthVar;
        long jA;
        Set set2;
        long j;
        Collection collection;
        Collection collection2;
        Iterable iterable;
        ArrayList arrayListF1;
        HashSet hashSet;
        ArrayList arrayList;
        int size;
        int i;
        ArrayList arrayList2;
        int size2;
        yre yreVar;
        String strB;
        Integer num;
        k3b k3bVar;
        Object acdVar;
        String strD;
        Object obj;
        if (la3Var instanceof gth) {
            gthVar = (gth) la3Var;
            int i2 = gthVar.B;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gthVar.B = i2 - Integer.MIN_VALUE;
            } else {
                gthVar = new gth(this, la3Var);
            }
        } else {
            gthVar = new gth(this, la3Var);
        }
        Object objM0 = gthVar.z;
        int i3 = gthVar.B;
        int i4 = 0;
        ate ateVar = this.c;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i3 == 0) {
            d26.N(objM0);
            gu3 gu3Var = gu3.a;
            jA = gu3.A();
            String strL = gu3.L(new Long(jA - 1209600000));
            if (strL == null) {
                strL = "";
            }
            String strX1 = xcg.x1(10, strL);
            String strL2 = gu3.L(new Long(jA + 1209600000));
            String strX2 = xcg.x1(10, strL2 != null ? strL2 : "");
            gthVar.v = set;
            gthVar.x = jA;
            gthVar.y = 1209600000;
            gthVar.B = 1;
            objM0 = leg.M0(gthVar, new ku4(strX1, strX2, ja3Var, (byte) 13), ateVar.a, true, false);
            if (objM0 != jc3Var) {
                set2 = set;
                j = 1209600000;
            }
            return jc3Var;
        }
        if (i3 == 1) {
            j = gthVar.y;
            jA = gthVar.x;
            set2 = gthVar.v;
            d26.N(objM0);
        } else {
            if (i3 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            collection2 = gthVar.w;
            Set set3 = gthVar.v;
            d26.N(objM0);
        }
        iterable = (List) objM0;
        collection = collection2;
        arrayListF1 = ql2.f1(collection, iterable);
        hashSet = new HashSet();
        arrayList = new ArrayList();
        size = arrayListF1.size();
        i = 0;
        while (i < size) {
            obj = arrayListF1.get(i);
            i++;
            if (hashSet.add(((yre) obj).a())) {
                arrayList.add(obj);
            }
        }
        arrayList2 = new ArrayList();
        size2 = arrayList.size();
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            yreVar = (yre) obj2;
            strB = yreVar.b();
            if (strB != null || xcg.X0(strB)) {
                num = null;
            } else {
                try {
                    wa7 wa7Var = (wa7) xa7.g(this.b.d(strB)).get("trakt");
                    acdVar = (wa7Var == null || (strD = xa7.h(wa7Var).d()) == null) ? null : edg.G0(10, strD);
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                if (acdVar instanceof acd) {
                    acdVar = null;
                }
                num = (Integer) acdVar;
                if (num == null || num.intValue() <= 0) {
                    num = null;
                }
            }
            if (num != null) {
                k3bVar = new k3b(yreVar.a(), new Integer(num.intValue()));
            } else {
                k3bVar = null;
            }
            if (k3bVar != null) {
                arrayList2.add(k3bVar);
            }
        }
        return jk8.b0(ql2.q1(arrayList2, 60));
        collection = (Collection) objM0;
        if (!set2.isEmpty()) {
            List listY1 = ql2.y1(set2);
            gthVar.v = null;
            gthVar.w = collection;
            gthVar.x = jA;
            gthVar.y = (int) j;
            gthVar.B = 2;
            Object objO = ateVar.o(listY1, gthVar);
            if (objO != jc3Var) {
                collection2 = collection;
                objM0 = objO;
                iterable = (List) objM0;
                collection = collection2;
            }
            return jc3Var;
        }
        iterable = mp4.q;
        arrayListF1 = ql2.f1(collection, iterable);
        hashSet = new HashSet();
        arrayList = new ArrayList();
        size = arrayListF1.size();
        i = 0;
        while (i < size) {
            obj = arrayListF1.get(i);
            i++;
            if (hashSet.add(((yre) obj).a())) {
                arrayList.add(obj);
            }
        }
        arrayList2 = new ArrayList();
        size2 = arrayList.size();
        while (i4 < size2) {
            Object obj3 = arrayList.get(i4);
            i4++;
            yreVar = (yre) obj3;
            strB = yreVar.b();
            if (strB != null) {
                num = null;
            } else {
                num = null;
            }
            if (num != null) {
                k3bVar = new k3b(yreVar.a(), new Integer(num.intValue()));
            } else {
                k3bVar = null;
            }
            if (k3bVar != null) {
                arrayList2.add(k3bVar);
            }
        }
        return jk8.b0(ql2.q1(arrayList2, 60));
    }
}
