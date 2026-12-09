package defpackage;

import java.util.Date;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b4d extends ojg implements ut5 {
    public final /* synthetic */ g4d w;
    public final /* synthetic */ int x;
    public final /* synthetic */ Date y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4d(g4d g4dVar, int i, Date date, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = g4dVar;
        this.x = i;
        this.y = date;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((b4d) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new b4d(this.w, this.x, this.y, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        qcb qcbVarD;
        d26.N(obj);
        try {
            g4d g4dVar = this.w;
            Object obj2 = g4dVar.o;
            int i = this.x;
            Date date = this.y;
            synchronized (obj2) {
                if (g4dVar.n.get() != i) {
                    woi woiVar = woi.a;
                    this.w.k(this.x);
                    return woiVar;
                }
                g4dVar.p = new Date();
                g4dVar.q = null;
                g4dVar.r = true;
                if (date != null && (qcbVarD = g4dVar.b.d()) != null) {
                    vx vxVar = g4dVar.b;
                    Long l = new Long(date.getTime());
                    String str = qcbVarD.a;
                    String str2 = qcbVarD.b;
                    List list = qcbVarD.c;
                    List list2 = qcbVarD.d;
                    Map map = qcbVarD.e;
                    str.getClass();
                    str2.getClass();
                    list.getClass();
                    list2.getClass();
                    map.getClass();
                    qcb qcbVar = new qcb(str, str2, list, list2, map, l);
                    synchronized (vxVar.c) {
                        if (vxVar.i(qcbVar)) {
                            vxVar.d = qcbVar;
                            vxVar.a = true;
                        }
                    }
                }
                this.w.k(this.x);
                return woi.a;
            }
        } catch (Throwable th) {
            g4d g4dVar2 = this.w;
            int i2 = this.x;
            int i3 = g4d.x;
            g4dVar2.k(i2);
            throw th;
        }
    }
}
