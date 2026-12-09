package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vzd extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ wzd z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vzd(byte b, ja3 ja3Var, wzd wzdVar) {
        super(2, ja3Var);
        this.w = b;
        this.z = wzdVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        tx4 tx4Var = (tx4) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((vzd) v(ja3Var, tx4Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        wzd wzdVar = this.z;
        switch (b) {
            case 0:
                vzd vzdVar = new vzd((byte) 0, ja3Var, wzdVar);
                vzdVar.y = obj;
                return vzdVar;
            case 1:
                vzd vzdVar2 = new vzd((byte) 1, ja3Var, wzdVar);
                vzdVar2.y = obj;
                return vzdVar2;
            default:
                vzd vzdVar3 = new vzd((byte) 2, ja3Var, wzdVar);
                vzdVar3.y = obj;
                return vzdVar3;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        wzd wzdVar = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                tx4 tx4Var = (tx4) this.y;
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                w6j w6jVar = wzdVar.k;
                String str = tx4Var.a;
                int i = tx4Var.b;
                int i2 = tx4Var.c;
                this.y = null;
                this.x = true;
                return w6jVar.G(str, i, i2, true, this) == jc3Var ? jc3Var : woiVar;
            case 1:
                tx4 tx4Var2 = (tx4) this.y;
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
                w6j w6jVar2 = wzdVar.k;
                String str2 = tx4Var2.a;
                int i3 = tx4Var2.b;
                int i4 = tx4Var2.c;
                this.y = null;
                this.x = true;
                Enum enumH = w6jVar2.h(i3, i4, this, str2);
                return enumH == jc3Var ? jc3Var : enumH;
            default:
                tx4 tx4Var3 = (tx4) this.y;
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                lxc lxcVar = wzdVar.j;
                String str3 = tx4Var3.a;
                int i5 = tx4Var3.b;
                int i6 = tx4Var3.c;
                this.y = null;
                this.x = true;
                return lxcVar.y(str3, i5, i6, true, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
