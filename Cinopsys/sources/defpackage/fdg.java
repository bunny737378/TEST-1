package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fdg extends x42 {
    public int q;
    public final /* synthetic */ CharSequence t;

    public fdg(CharSequence charSequence) {
        this.t = charSequence;
    }

    @Override // defpackage.x42
    public final char a() {
        int i = this.q;
        this.q = i + 1;
        return this.t.charAt(i);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.q < this.t.length();
    }
}
