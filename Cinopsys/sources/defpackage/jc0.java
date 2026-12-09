package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jc0 {
    public final String a;

    public jc0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof jc0) && e77.i(((jc0) obj).a, this.a);
        }
        return true;
    }
}
