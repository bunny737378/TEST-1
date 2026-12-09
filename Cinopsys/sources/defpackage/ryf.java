package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ryf implements vk4 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public ryf(int i) {
        this.a = i;
    }

    @Override // defpackage.b30
    public final gxi a(zji zjiVar) {
        return new lxi(this.a);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ryf) && ((ryf) obj).a == this.a;
    }

    public final int hashCode() {
        return this.a;
    }
}
