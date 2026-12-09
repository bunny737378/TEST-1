package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class qfj extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ wgj y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qfj(wgj wgjVar, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = wgjVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((qfj) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        wgj wgjVar = this.y;
        switch (b) {
            case 0:
                return new qfj(wgjVar, ja3Var, (byte) 0);
            default:
                return new qfj(wgjVar, ja3Var, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0077  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        ha4 ha4Var;
        byte b = this.w;
        wgj wgjVar = this.y;
        jc3 jc3Var = jc3.q;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    this.x = true;
                    obj = wgjVar.Q(this);
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = ((Iterable) obj).iterator();
                while (it.hasNext()) {
                    String str = ((dkj) it.next()).b;
                    if (str == null) {
                        ha4Var = null;
                    } else {
                        if (xcg.X0(str)) {
                            str = null;
                        }
                        if (str != null) {
                            ha4Var = new ha4(str, str);
                        } else {
                            ha4Var = null;
                        }
                    }
                    if (ha4Var != null) {
                        arrayList.add(ha4Var);
                    }
                }
                return arrayList;
            default:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                rji rjiVar = wgjVar.r;
                qfj qfjVar = new qfj(wgjVar, ja3Var, (byte) 0);
                this.x = true;
                Object objB = rjiVar.b(woi.a, false, qfjVar, this);
                return objB == jc3Var ? jc3Var : objB;
        }
    }
}
