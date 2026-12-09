package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class qrj implements w58 {
    public static final List h = bn1.O(rmg.D, rmg.E, rmg.F, rmg.G, rmg.H, rmg.I, rmg.O, rmg.P, rmg.Q, rmg.R);
    public final poj a;
    public final rnj b;
    public final gqj c;
    public final zqj d;
    public final utg e;
    public final zsg f;
    public final v4a g;

    public qrj(poj pojVar, rnj rnjVar, gqj gqjVar, zqj zqjVar, utg utgVar, zsg zsgVar) {
        pojVar.getClass();
        rnjVar.getClass();
        gqjVar.getClass();
        zqjVar.getClass();
        utgVar.getClass();
        zsgVar.getClass();
        this.a = pojVar;
        this.b = rnjVar;
        this.c = gqjVar;
        this.d = zqjVar;
        this.e = utgVar;
        this.f = zsgVar;
        new ef8("WetrakrListSyncEngine");
        this.g = new v4a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w58
    public final Object a(long j, ja3 ja3Var) {
        prj prjVar;
        gqj gqjVar;
        long j2;
        if (ja3Var instanceof prj) {
            prjVar = (prj) ja3Var;
            int i = prjVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                prjVar.A = i - Integer.MIN_VALUE;
            } else {
                prjVar = new prj(this, (la3) ja3Var);
            }
        } else {
            prjVar = new prj(this, (la3) ja3Var);
        }
        Object objV = prjVar.y;
        int i2 = prjVar.A;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objV);
            jog jogVarY0 = this.f.y0(wv0.x);
            gqjVar = this.c;
            prjVar.x = gqjVar;
            int i3 = (int) j;
            prjVar.v = i3;
            prjVar.w = i3;
            prjVar.A = 1;
            objV = bf3.v(jogVarY0, prjVar);
            if (objV != jc3Var) {
                j2 = j;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objV);
                return objV;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j = prjVar.w;
        j2 = prjVar.v;
        gqjVar = prjVar.x;
        d26.N(objV);
        boolean zBooleanValue = ((Boolean) objV).booleanValue();
        prjVar.x = null;
        prjVar.v = (int) j2;
        prjVar.A = 2;
        Object objP = gqjVar.p(j, zBooleanValue, prjVar);
        return objP == jc3Var ? jc3Var : objP;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0094  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:37:0x00df  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:44:0x0103  */
    /* JADX WARN: Code duplicated, block: B:45:0x0108  */
    /* JADX WARN: Code duplicated, block: B:46:0x010d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0112  */
    /* JADX WARN: Code duplicated, block: B:50:0x0119  */
    /* JADX WARN: Code duplicated, block: B:53:0x0122  */
    /* JADX WARN: Code duplicated, block: B:56:0x012a  */
    /* JADX WARN: Code duplicated, block: B:59:0x014c  */
    /* JADX WARN: Code duplicated, block: B:60:0x014e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0119 -> B:51:0x011e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(defpackage.la3 r22) {
        /*
            Method dump skipped, instruction units count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qrj.b(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(la3 la3Var) throws Throwable {
        orj orjVar;
        v4a v4aVar;
        Throwable th;
        v4a v4aVar2;
        if (la3Var instanceof orj) {
            orjVar = (orj) la3Var;
            int i = orjVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                orjVar.y = i - Integer.MIN_VALUE;
            } else {
                orjVar = new orj(this, la3Var);
            }
        } else {
            orjVar = new orj(this, la3Var);
        }
        Object obj = orjVar.w;
        int i2 = orjVar.y;
        Object obj2 = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(obj);
                v4aVar = this.g;
                orjVar.v = v4aVar;
                orjVar.y = 1;
                if (v4aVar.c(orjVar) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                v4aVar2 = orjVar.v;
                try {
                    d26.N(obj);
                    v68 v68Var = (v68) obj;
                    v4aVar2.g(null);
                    return v68Var;
                } catch (Throwable th2) {
                    th = th2;
                    v4aVar2.g(null);
                    throw th;
                }
            }
            v4a v4aVar3 = orjVar.v;
            d26.N(obj);
            v4aVar = v4aVar3;
            orjVar.v = v4aVar;
            orjVar.y = 2;
            Object objB = b(orjVar);
            if (objB != obj2) {
                v4a v4aVar4 = v4aVar;
                obj = objB;
                v4aVar2 = v4aVar4;
                v68 v68Var2 = (v68) obj;
                v4aVar2.g(null);
                return v68Var2;
            }
            return obj2;
        } catch (Throwable th3) {
            v4a v4aVar5 = v4aVar;
            th = th3;
            v4aVar2 = v4aVar5;
            v4aVar2.g(null);
            throw th;
        }
    }
}
