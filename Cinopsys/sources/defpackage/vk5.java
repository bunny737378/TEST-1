package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vk5 implements al5 {
    public final long a;
    public final String b;

    public vk5(String str, long j) {
        this.a = j;
        this.b = str;
    }

    public final long a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vk5)) {
            return false;
        }
        vk5 vk5Var = (vk5) obj;
        return this.a == vk5Var.a && this.b.equals(vk5Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sbJ = ee6.j(this.a, "CancelPendingRequest(requestId=", ", userSlug=", this.b);
        sbJ.append(")");
        return sbJ.toString();
    }
}
