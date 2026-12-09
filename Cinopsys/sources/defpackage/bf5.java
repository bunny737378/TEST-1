package defpackage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class bf5 {
    public static final bf5 a = new bf5();
    public static final Map b = Collections.synchronizedMap(new LinkedHashMap());

    public static ze5 a(lbe lbeVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(lbeVar);
        if (obj != null) {
            return (ze5) obj;
        }
        qp3.h(lbeVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005d  */
    /* JADX WARN: Code duplicated, block: B:19:0x008e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x008f  */
    /* JADX WARN: Code duplicated, block: B:23:0x009b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x008f -> B:21:0x0090). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(defpackage.ja3 r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof defpackage.af5
            if (r0 == 0) goto L13
            r0 = r9
            af5 r0 = (defpackage.af5) r0
            int r1 = r0.C
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.C = r1
            goto L18
        L13:
            af5 r0 = new af5
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r8 = r0.A
            int r9 = r0.C
            r1 = 0
            r2 = 1
            if (r9 == 0) goto L36
            if (r9 != r2) goto L30
            java.lang.Object r9 = r0.z
            java.util.LinkedHashMap r3 = r0.y
            lbe r4 = r0.x
            java.util.Iterator r5 = r0.w
            java.util.LinkedHashMap r6 = r0.v
            defpackage.d26.N(r8)
            goto L90
        L30:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            return r1
        L36:
            defpackage.d26.N(r8)
            java.util.Map r8 = defpackage.bf5.b
            r8.getClass()
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            int r3 = r8.size()
            int r3 = defpackage.kk8.Q(r3)
            r9.<init>(r3)
            java.util.Set r8 = r8.entrySet()
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r8 = r8.iterator()
            r5 = r8
            r3 = r9
        L57:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto La8
            java.lang.Object r8 = r5.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            java.lang.Object r9 = r8.getKey()
            java.lang.Object r4 = r8.getKey()
            lbe r4 = (defpackage.lbe) r4
            java.lang.Object r8 = r8.getValue()
            ze5 r8 = (defpackage.ze5) r8
            bf0 r6 = new bf0
            r7 = 12
            r6.<init>(r8, r7)
            r0.v = r3
            r0.w = r5
            r0.x = r4
            r0.y = r3
            r0.z = r9
            r0.C = r2
            java.lang.Object r8 = defpackage.tl8.O(r6, r0)
            jc3 r6 = defpackage.jc3.q
            if (r8 != r6) goto L8f
            return r6
        L8f:
            r6 = r3
        L90:
            r4.getClass()
            ze5 r8 = a(r4)
            ge3 r8 = r8.b
            if (r8 == 0) goto La0
            r3.put(r9, r8)
            r3 = r6
            goto L57
        La0:
            java.lang.String r8 = "Subscriber "
            java.lang.String r9 = " has not been registered."
            defpackage.qp3.h(r4, r9, r8)
            return r1
        La8:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf5.b(ja3):java.lang.Object");
    }
}
