package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class ikj {
    public final utg a;
    public final l6k b;
    public final i23 c;
    public final i23 d;

    public ikj(utg utgVar, l6k l6kVar) {
        utgVar.getClass();
        l6kVar.getClass();
        this.a = utgVar;
        this.b = l6kVar;
        new ef8("WetrakrHeldRemovals");
        this.c = new i23();
        this.d = new i23();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0292 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x011b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x0172 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x00e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x00cc A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x00cc A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x01e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x01d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x0201 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x01f0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:25:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:61:0x017a  */
    /* JADX WARN: Code duplicated, block: B:63:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:69:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:85:0x0225  */
    /* JADX WARN: Code duplicated, block: B:89:0x026e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0298  */
    /* JADX WARN: Code duplicated, block: B:98:0x02a5 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x01b1 -> B:66:0x01b5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x01c0 -> B:67:0x01bd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:86:0x0265 -> B:88:0x0268). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.io.Serializable a(java.util.ArrayList r21, defpackage.la3 r22) {
        /*
            Method dump skipped, instruction units count: 685
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ikj.a(java.util.ArrayList, la3):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(vtg vtgVar, la3 la3Var) {
        hkj hkjVar;
        if (la3Var instanceof hkj) {
            hkjVar = (hkj) la3Var;
            int i = hkjVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                hkjVar.y = i - Integer.MIN_VALUE;
            } else {
                hkjVar = new hkj(this, la3Var);
            }
        } else {
            hkjVar = new hkj(this, la3Var);
        }
        Object objN = hkjVar.w;
        int i2 = hkjVar.y;
        if (i2 == 0) {
            d26.N(objN);
            hkjVar.v = vtgVar;
            hkjVar.y = 1;
            objN = this.b.n(hkjVar);
            jc3 jc3Var = jc3.q;
            if (objN == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vtgVar = hkjVar.v;
            d26.N(objN);
        }
        Long l = (Long) objN;
        if (l != null) {
            return Boolean.valueOf(l.longValue() >= vtgVar.d() + 60000);
        }
        return Boolean.FALSE;
    }

    public final void c(List list) {
        list.getClass();
        gu3 gu3Var = gu3.a;
        long jA = gu3.A();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            vtg vtgVar = (vtg) it.next();
            String lowerCase = vtgVar.j().name().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            this.d.g(lra.p(lowerCase, ":", vtgVar.b()), Long.valueOf(jA));
        }
    }
}
