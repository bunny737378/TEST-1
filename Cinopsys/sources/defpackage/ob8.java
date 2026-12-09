package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ob8 {
    public final tgd a;
    public final hi2 c;
    public final jk2 e;
    public final ts0 b = new ts0(this, (byte) 17);
    public final ts0 d = new ts0(this, (byte) 18);

    public ob8(tgd tgdVar) {
        byte b = 3;
        this.c = new hi2(b);
        this.a = tgdVar;
        this.e = new jk2(this, b);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    /* JADX WARN: Code duplicated, block: B:20:0x005a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0082  */
    /* JADX WARN: Code duplicated, block: B:23:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0085 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static java.lang.Object h(defpackage.ob8 r16, java.lang.String r17, java.util.ArrayList r18, defpackage.la3 r19) {
        /*
            r0 = r19
            boolean r1 = r0 instanceof defpackage.bb8
            if (r1 == 0) goto L17
            r1 = r0
            bb8 r1 = (defpackage.bb8) r1
            int r2 = r1.B
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.B = r2
            r2 = r16
            goto L1e
        L17:
            bb8 r1 = new bb8
            r2 = r16
            r1.<init>(r2, r0)
        L1e:
            java.lang.Object r0 = r1.z
            int r3 = r1.B
            r4 = 0
            r5 = 0
            r6 = 1
            if (r3 == 0) goto L3e
            if (r3 != r6) goto L38
            int r2 = r1.y
            java.util.Iterator r3 = r1.x
            java.lang.String r7 = r1.w
            ob8 r8 = r1.v
            defpackage.d26.N(r0)
            r10 = r7
            r11 = r8
        L36:
            r0 = r2
            goto L4a
        L38:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            return r4
        L3e:
            defpackage.d26.N(r0)
            java.util.Iterator r0 = r18.iterator()
            r10 = r17
            r3 = r0
            r11 = r2
            r0 = r5
        L4a:
            boolean r2 = r3.hasNext()
            woi r15 = defpackage.woi.a
            if (r2 == 0) goto L8a
            java.lang.Object r2 = r3.next()
            int r7 = r0 + 1
            if (r0 < 0) goto L86
            k3b r2 = (defpackage.k3b) r2
            java.lang.Object r0 = r2.q
            r12 = r0
            wh9 r12 = (defpackage.wh9) r12
            java.lang.Object r0 = r2.t
            r13 = r0
            java.lang.String r13 = (java.lang.String) r13
            long r8 = (long) r7
            r1.v = r11
            r1.w = r10
            r1.x = r3
            r1.y = r7
            r1.B = r6
            tgd r0 = r11.a
            r2 = r7
            nb8 r7 = new nb8
            r14 = 0
            r7.<init>(r8, r10, r11, r12, r13, r14)
            java.lang.Object r0 = defpackage.leg.M0(r1, r7, r0, r5, r6)
            jc3 r7 = defpackage.jc3.q
            if (r0 != r7) goto L83
            r15 = r0
        L83:
            if (r15 != r7) goto L36
            return r7
        L86:
            defpackage.bn1.b0()
            throw r4
        L8a:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ob8.h(ob8, java.lang.String, java.util.ArrayList, la3):java.lang.Object");
    }

    public final Object a(String str, ja3 ja3Var) {
        return leg.M0(ja3Var, new pu4(str, null, (byte) 27), this.a, true, false);
    }

    public final Object b(String str, List list, ojg ojgVar) {
        StringBuilder sbH = q8k.h("\n        DELETE FROM local_list_items\n        WHERE list_local_id = ?\n        AND (media_type || '-' || backend_id) IN (");
        qgl.h(list.size(), sbH);
        sbH.append(")");
        sbH.append("\n");
        sbH.append("    ");
        Object objM0 = leg.M0(ojgVar, new cu4(sbH.toString(), str, list, null, (byte) 4), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final Object c(String str, ja3 ja3Var) {
        return leg.M0(ja3Var, new gb8(str, this, null, (byte) 0), this.a, true, false);
    }

    public final Object d(String str, la3 la3Var) {
        return leg.M0(la3Var, new gb8(str, this, null, (byte) 1), this.a, true, false);
    }

    public final Object e(List list, ja3 ja3Var) {
        Object objM0 = leg.M0(ja3Var, new it7((byte) 8, null, this, list), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }

    public final c83 f(wh9 wh9Var) {
        dc1 dc1Var = new dc1((byte) 8, (ja3) null, (Object) this, (Object) wh9Var);
        return jn4.D(this.a, new String[]{"local_list_items", "local_lists"}, dc1Var);
    }

    public final Object g(ArrayList arrayList, ojg ojgVar) {
        Object objM0 = leg.M0(ojgVar, new lb8(this, arrayList, null, (byte) 1), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }
}
