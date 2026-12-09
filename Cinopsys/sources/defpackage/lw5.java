package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class lw5 implements ati {
    public final boolean a;

    public lw5(boolean z) {
        this.a = z;
    }

    @Override // defpackage.ati
    public final boolean a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lw5) && this.a == ((lw5) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.l(new StringBuilder("GetBillingConfigUseCaseParams(appInBackground="), this.a, ')');
    }
}
