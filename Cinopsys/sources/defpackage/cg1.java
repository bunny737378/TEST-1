package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cg1 extends ad1 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cg1(u53 u53Var, byte b) {
        super(u53Var);
        this.b = b;
    }

    @Override // defpackage.t53
    public final boolean c(bdk bdkVar) {
        byte b = this.b;
        bdkVar.getClass();
        switch (b) {
            case 0:
                return bdkVar.j.c;
            case 1:
                return bdkVar.j.e;
            default:
                return bdkVar.j.f;
        }
    }

    @Override // defpackage.ad1
    public final int d() {
        switch (this.b) {
            case 0:
                return 6;
            case 1:
                return 5;
            default:
                return 9;
        }
    }

    @Override // defpackage.ad1
    public final boolean e(Object obj) {
        boolean zBooleanValue;
        switch (this.b) {
            case 0:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
            case 1:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
            default:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
        }
        return !zBooleanValue;
    }
}
