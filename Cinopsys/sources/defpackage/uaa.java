package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uaa {
    public final boolean a;

    public uaa(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof uaa) && this.a == ((uaa) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a) + ((vaa.q.hashCode() + 982260740) * 31);
    }

    public final String toString() {
        return "NewFeature(id=app_icons, area=" + vaa.q + ", available=" + this.a + ")";
    }
}
