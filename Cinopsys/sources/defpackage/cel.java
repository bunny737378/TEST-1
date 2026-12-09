package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cel extends ibl {
    public final /* synthetic */ uel z;

    public cel(uel uelVar) {
        this.z = uelVar;
    }

    @Override // defpackage.ibl
    public final String c() {
        ocl oclVar = (ocl) this.z.q.get();
        return oclVar == null ? "Completer object has been garbage collected, future will fail soon" : lra.p("tag=[", String.valueOf(oclVar.a), "]");
    }
}
