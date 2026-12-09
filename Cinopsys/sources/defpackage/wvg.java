package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class wvg implements g8b {
    public static final vvg Companion = new vvg();
    public final int a;
    public final String b;
    public final f4g c;
    public final String d;

    public /* synthetic */ wvg(int i, int i2, String str, f4g f4gVar, String str2) {
        if (7 != (i & 7)) {
            n7b.c0(i, 7, uvg.a.e());
            throw null;
        }
        this.a = i2;
        this.b = str;
        this.c = f4gVar;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wvg)) {
            return false;
        }
        wvg wvgVar = (wvg) obj;
        return this.a == wvgVar.a && e77.i(this.b, wvgVar.b) && e77.i(this.c, wvgVar.c) && e77.i(this.d, wvgVar.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + bjb.e(this.a * 31, 31, this.b)) * 31;
        String str = this.d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TabControlButtonComponent(tabIndex=");
        sb.append(this.a);
        sb.append(", tabId=");
        sb.append(this.b);
        sb.append(", stack=");
        sb.append(this.c);
        sb.append(", name=");
        return tb2.p(sb, this.d, ')');
    }
}
