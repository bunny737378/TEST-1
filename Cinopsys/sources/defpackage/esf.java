package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class esf extends bf3 {
    public final fgc l;
    public final f4b m = tl8.B(null);

    public esf(fgc fgcVar) {
        this.l = fgcVar;
    }

    @Override // defpackage.bf3
    public final Object B(fgc fgcVar) {
        if (fgcVar != this.l) {
            j17.c("Check failed.");
        }
        Object value = this.m.getValue();
        if (value == null) {
            return null;
        }
        return value;
    }

    @Override // defpackage.bf3
    public final void d0(fgc fgcVar, Object obj) {
        if (fgcVar != this.l) {
            j17.c("Check failed.");
        }
        this.m.setValue(obj);
    }

    @Override // defpackage.bf3
    public final boolean l(fgc fgcVar) {
        return fgcVar == this.l;
    }
}
