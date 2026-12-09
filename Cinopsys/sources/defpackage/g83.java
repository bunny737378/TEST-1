package defpackage;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class g83 implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rg5 t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Serializable v;
    public final /* synthetic */ Serializable w;

    public /* synthetic */ g83(rg5 rg5Var, Object obj, Serializable serializable, Serializable serializable2, byte b) {
        this.q = b;
        this.t = rg5Var;
        this.u = obj;
        this.v = serializable;
        this.w = serializable2;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0067  */
    /* JADX WARN: Code duplicated, block: B:9:0x0028  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        d83 d83Var;
        oog oogVar;
        byte b = this.q;
        woi woiVar = woi.a;
        Serializable serializable = this.w;
        Serializable serializable2 = this.v;
        Object obj = this.u;
        rg5 rg5Var = this.t;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof d83) {
                    d83Var = (d83) ja3Var;
                    int i = d83Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        d83Var.w = i - Integer.MIN_VALUE;
                    } else {
                        d83Var = new d83(this, ja3Var);
                    }
                } else {
                    d83Var = new d83(this, ja3Var);
                }
                Object obj2 = d83Var.v;
                int i2 = d83Var.w;
                if (i2 == 0) {
                    d26.N(obj2);
                    f83 f83Var = new f83(sg5Var, (i83) obj, (ArrayList) serializable2, (ybe) serializable);
                    d83Var.w = 1;
                    return rg5Var.a(f83Var, d83Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof oog) {
                    oogVar = (oog) ja3Var;
                    int i3 = oogVar.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        oogVar.w = i3 - Integer.MIN_VALUE;
                    } else {
                        oogVar = new oog(this, ja3Var);
                    }
                } else {
                    oogVar = new oog(this, ja3Var);
                }
                Object obj3 = oogVar.v;
                int i4 = oogVar.w;
                if (i4 == 0) {
                    d26.N(obj3);
                    e42 e42Var = new e42(sg5Var, (zsg) obj, (wv0) serializable2, (b0) serializable);
                    oogVar.w = 1;
                    return rg5Var.a(e42Var, oogVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i4 == 1) {
                    d26.N(obj3);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
