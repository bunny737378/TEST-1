package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sz1 implements sg5, du5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ sz1(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // defpackage.du5
    public final qt5 c() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                return new fu5(2, (d6) obj, d77.class, "suspendConversion0", "suspendConversion0(Lkotlin/jvm/functions/Function1;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            default:
                return new hh(2, (AtomicReference) obj, AtomicReference.class, "set", "set(Ljava/lang/Object;)V", 4);
        }
    }

    public final boolean equals(Object obj) {
        switch (this.q) {
            case 0:
                if ((obj instanceof sg5) && (obj instanceof du5)) {
                    return c().equals(((du5) obj).c());
                }
                return false;
            default:
                if ((obj instanceof sg5) && (obj instanceof du5)) {
                    return c().equals(((du5) obj).c());
                }
                return false;
        }
    }

    public final int hashCode() {
        switch (this.q) {
            case 0:
                break;
        }
        return c().hashCode();
    }

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj2 = this.t;
        switch (b) {
            case 0:
                ((d6) obj2).j(new Integer(((Number) obj).intValue()));
                break;
            default:
                ((AtomicReference) obj2).set((eae) obj);
                break;
        }
        return woiVar;
    }
}
