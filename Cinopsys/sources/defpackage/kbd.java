package defpackage;

import android.content.res.Resources;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class kbd {
    public final Resources a;
    public final Resources.Theme b;

    public kbd(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && kbd.class == obj.getClass()) {
            kbd kbdVar = (kbd) obj;
            if (this.a.equals(kbdVar.a) && Objects.equals(this.b, kbdVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
