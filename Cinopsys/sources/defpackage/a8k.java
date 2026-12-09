package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class a8k implements d8k {
    public final String a;

    public a8k(String str) {
        str.getClass();
        this.a = str;
    }

    @Override // defpackage.d8k
    public final long getId() {
        return ("header|" + this.a).hashCode();
    }
}
