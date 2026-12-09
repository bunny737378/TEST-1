package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fug {
    public static final eug Companion = new eug();
    public final vkg a;
    public final vkg b;
    public final vkg c;
    public final vkg d;
    public final qmg e;

    public /* synthetic */ fug(int i, vkg vkgVar, vkg vkgVar2, vkg vkgVar3, vkg vkgVar4, qmg qmgVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = vkgVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = vkgVar2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = vkgVar3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = vkgVar4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = qmgVar;
        }
    }

    public final vkg a() {
        return this.a;
    }

    public final vkg b() {
        return this.b;
    }

    public final vkg c() {
        return this.c;
    }

    public final qmg d() {
        return this.e;
    }

    public final vkg e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fug)) {
            return false;
        }
        fug fugVar = (fug) obj;
        return e77.i(this.a, fugVar.a) && e77.i(this.b, fugVar.b) && e77.i(this.c, fugVar.c) && e77.i(this.d, fugVar.d) && e77.i(this.e, fugVar.e);
    }

    public final int hashCode() {
        vkg vkgVar = this.a;
        int iHashCode = (vkgVar == null ? 0 : vkgVar.hashCode()) * 31;
        vkg vkgVar2 = this.b;
        int iHashCode2 = (iHashCode + (vkgVar2 == null ? 0 : vkgVar2.hashCode())) * 31;
        vkg vkgVar3 = this.c;
        int iHashCode3 = (iHashCode2 + (vkgVar3 == null ? 0 : vkgVar3.hashCode())) * 31;
        vkg vkgVar4 = this.d;
        int iHashCode4 = (iHashCode3 + (vkgVar4 == null ? 0 : vkgVar4.hashCode())) * 31;
        qmg qmgVar = this.e;
        return iHashCode4 + (qmgVar != null ? qmgVar.hashCode() : 0);
    }

    public final String toString() {
        return "SyncResponse(added=" + this.a + ", deleted=" + this.b + ", existing=" + this.c + ", updated=" + this.d + ", notFound=" + this.e + ")";
    }
}
