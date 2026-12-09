package defpackage;

import android.text.Editable;

/* JADX INFO: loaded from: classes2.dex */
public final class oo4 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile oo4 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new i2g(cls, charSequence) : super.newEditable(charSequence);
    }
}
