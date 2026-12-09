package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class lc7 extends c2 {
    public final ja7 f;
    public final int g;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc7(ha7 ha7Var, ja7 ja7Var) {
        super(ha7Var, null);
        ha7Var.getClass();
        this.f = ja7Var;
        this.g = ja7Var.q.size();
        this.h = -1;
    }

    @Override // defpackage.c2
    public final wa7 G(String str) {
        str.getClass();
        return (wa7) this.f.q.get(Integer.parseInt(str));
    }

    @Override // defpackage.c2
    public final String S(i9e i9eVar, int i) {
        i9eVar.getClass();
        return String.valueOf(i);
    }

    @Override // defpackage.c2
    public final wa7 U() {
        return this.f;
    }

    @Override // defpackage.h13
    public final int k(i9e i9eVar) {
        i9eVar.getClass();
        int i = this.h;
        if (i >= this.g - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.h = i2;
        return i2;
    }
}
