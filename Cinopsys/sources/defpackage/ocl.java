package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ocl {
    public Object a;
    public uel b;
    public kfl c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        uel uelVar = this.b;
        if (uelVar != null) {
            cel celVar = uelVar.t;
            celVar.getClass();
            if (obj == null) {
                obj = ibl.y;
            }
            if (ibl.x.S(celVar, null, obj)) {
                ibl.d(celVar);
                this.a = null;
                this.b = null;
                this.c = null;
            }
        }
    }

    public final void finalize() {
        kfl kflVar;
        uel uelVar = this.b;
        if (uelVar != null) {
            cel celVar = uelVar.t;
            if (!celVar.isDone()) {
                if (ibl.x.S(celVar, null, new e0l(new d3("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a)), (byte) 3)))) {
                    ibl.d(celVar);
                }
            }
        }
        if (this.d || (kflVar = this.c) == null) {
            return;
        }
        kflVar.i(null);
    }
}
