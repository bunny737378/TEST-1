package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ui9 {
    public final w1j a;
    public final mv9 b;
    public final ate c;
    public final m45 d;
    public final ac3 e;

    public ui9(w1j w1jVar, mv9 mv9Var, ate ateVar, m45 m45Var, ac3 ac3Var) {
        w1jVar.getClass();
        mv9Var.getClass();
        ateVar.getClass();
        m45Var.getClass();
        ac3Var.getClass();
        this.a = w1jVar;
        this.b = mv9Var;
        this.c = ateVar;
        this.d = m45Var;
        this.e = ac3Var;
    }

    public static LinkedHashSet a(List list, wh9 wh9Var) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((d45) obj).b == wh9Var) {
                arrayList.add(obj);
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            linkedHashSet.add(((d45) obj2).a);
        }
        return linkedHashSet;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0118  */
    /* JADX WARN: Code duplicated, block: B:31:0x0128  */
    /* JADX WARN: Code duplicated, block: B:38:0x0186  */
    /* JADX WARN: Code duplicated, block: B:41:0x0197  */
    /* JADX WARN: Code duplicated, block: B:51:0x0236  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0197 -> B:50:0x0234). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x020c -> B:49:0x0219). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(defpackage.ea8 r23, defpackage.ea8 r24, defpackage.la3 r25) {
        /*
            Method dump skipped, instruction units count: 589
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ui9.b(ea8, ea8, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00e7 A[LOOP:0: B:28:0x00e1->B:30:0x00e7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Type inference failed for: r6v1, types: [ja3, java.lang.String] */
    public final Serializable c(String str, String str2, la3 la3Var) {
        ti9 ti9Var;
        pw7 pw7VarW;
        Object obj;
        pw7 pw7Var;
        pw7 pw7Var2;
        pw7 pw7Var3;
        String str3 = str;
        String str4 = str2;
        if (la3Var instanceof ti9) {
            ti9Var = (ti9) la3Var;
            int i = ti9Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                ti9Var.B = i - Integer.MIN_VALUE;
            } else {
                ti9Var = new ti9(this, la3Var);
            }
        } else {
            ti9Var = new ti9(this, la3Var);
        }
        Object obj2 = ti9Var.z;
        int i2 = ti9Var.B;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj2);
            pw7VarW = bn1.w();
            ti9Var.v = str3;
            ti9Var.w = str4;
            ti9Var.x = pw7VarW;
            ti9Var.y = pw7VarW;
            ti9Var.B = 1;
            Object objM0 = leg.M0(ti9Var, new ku4(str3, str4, ja3Var, (byte) 10), this.b.a, true, false);
            if (objM0 != jc3Var) {
                obj = objM0;
                pw7Var = pw7VarW;
            }
            return jc3Var;
        }
        if (i2 == 1) {
            pw7 pw7Var4 = ti9Var.y;
            pw7 pw7Var5 = ti9Var.x;
            String str5 = ti9Var.w;
            String str6 = ti9Var.v;
            d26.N(obj2);
            pw7VarW = pw7Var4;
            str3 = str6;
            obj = obj2;
            pw7Var = pw7Var5;
            str4 = str5;
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            pw7Var2 = ti9Var.y;
            pw7Var3 = ti9Var.x;
            d26.N(obj2);
        }
        for (wre wreVar : (Iterable) obj2) {
            pw7Var2.add(new qj9(wreVar.c, wreVar.d, wreVar.e, wreVar.f, wreVar.a, o7g.j0(wreVar.i, wreVar.h), wreVar.g, wreVar.j, wreVar.k, wreVar.b, wh9.u));
        }
        return bn1.n(pw7Var3);
        for (hu9 hu9Var : (Iterable) obj) {
            pw7VarW.add(new qj9(hu9Var.c, null, hu9Var.d, hu9Var.e, hu9Var.a, true, false, hu9Var.f, hu9Var.g, hu9Var.b, wh9.t));
            ja3Var = null;
        }
        ?? r6 = ja3Var;
        ti9Var.v = r6;
        ti9Var.w = r6;
        ti9Var.x = pw7Var;
        ti9Var.y = pw7VarW;
        ti9Var.B = 2;
        Object objM1 = leg.M0(ti9Var, new ku4(str3, str4, r6, (byte) 14), this.c.a, true, false);
        if (objM1 != jc3Var) {
            pw7 pw7Var6 = pw7VarW;
            obj2 = objM1;
            pw7Var2 = pw7Var6;
            pw7Var3 = pw7Var;
            while (r2.hasNext()) {
                pw7Var2.add(new qj9(wreVar.c, wreVar.d, wreVar.e, wreVar.f, wreVar.a, o7g.j0(wreVar.i, wreVar.h), wreVar.g, wreVar.j, wreVar.k, wreVar.b, wh9.u));
            }
            return bn1.n(pw7Var3);
        }
        return jc3Var;
    }
}
