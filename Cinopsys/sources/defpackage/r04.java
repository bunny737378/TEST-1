package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class r04 implements b9e {
    public final CharSequence a;
    public final int b;
    public final ut5 c;

    public r04(CharSequence charSequence, int i, ut5 ut5Var) {
        charSequence.getClass();
        this.a = charSequence;
        this.b = i;
        this.c = ut5Var;
    }

    @Override // defpackage.b9e
    public final Iterator iterator() {
        return new q04(this);
    }
}
