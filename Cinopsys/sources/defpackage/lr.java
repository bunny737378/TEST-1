package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lr extends a7e {
    public final int h;

    public lr(int i) {
        this.h = i;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof lr) && ((lr) obj).h == this.h;
    }

    public final int hashCode() {
        return this.h * 31;
    }
}
