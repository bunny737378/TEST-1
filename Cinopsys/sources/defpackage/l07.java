package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class l07 implements b30 {
    public final vk4 a;
    public final i9d b;

    public l07(vk4 vk4Var, i9d i9dVar) {
        this.a = vk4Var;
        this.b = i9dVar;
        if (vk4Var instanceof tji) {
            tji tjiVar = (tji) vk4Var;
            if (tjiVar.a != 0 || tjiVar.b != 0) {
                return;
            }
        } else if (vk4Var instanceof ryf) {
            if (((ryf) vk4Var).a != 0) {
                return;
            }
        } else if (!(vk4Var instanceof be7) || ((be7) vk4Var).a.a != 0) {
            return;
        }
        ds.i("Animation to be infinitely repeated cannot have a 0-duration");
        throw null;
    }

    @Override // defpackage.b30
    public final dxi a(zji zjiVar) {
        return new lzc(this.a.a(zjiVar), this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l07)) {
            return false;
        }
        l07 l07Var = (l07) obj;
        return l07Var.a.equals(this.a) && l07Var.b == this.b;
    }

    public final int hashCode() {
        return (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
    }
}
