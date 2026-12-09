package defpackage;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final class syi {
    public final int a;
    public final Class b;
    public final byte c;
    public final byte d;
    public final /* synthetic */ byte e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public syi(byte b) {
        this(R.id.tag_screen_reader_focusable, Boolean.class, 0, 28);
        this.e = b;
        switch (b) {
            case 1:
                this(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28);
                break;
            case 2:
                this(R.id.tag_state_description, CharSequence.class, 64, 30);
                break;
            case 3:
                this(R.id.tag_accessibility_heading, Boolean.class, 0, 28);
                break;
            default:
                break;
        }
    }

    public final Object a(View view) {
        if (Build.VERSION.SDK_INT < this.c) {
            Object tag = view.getTag(this.a);
            if (this.b.isInstance(tag)) {
                return tag;
            }
            return null;
        }
        switch (this.e) {
            case 0:
                return Boolean.valueOf(yyi.c(view));
            case 1:
                return yyi.a(view);
            case 2:
                return azi.b(view);
            default:
                return Boolean.valueOf(yyi.b(view));
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0085  */
    /* JADX WARN: Failed to find 'out' block for switch in B:11:0x0031. Please report as an issue. */
    public final void b(View view, Object obj) {
        boolean zEquals;
        boolean z;
        n4 n4Var;
        int i = Build.VERSION.SDK_INT;
        byte b = this.c;
        byte b2 = this.e;
        if (i >= b) {
            switch (b2) {
                case 0:
                    yyi.f(view, ((Boolean) obj).booleanValue());
                    break;
                case 1:
                    yyi.e(view, (CharSequence) obj);
                    break;
                case 2:
                    azi.c(view, (CharSequence) obj);
                    break;
                default:
                    yyi.d(view, ((Boolean) obj).booleanValue());
                    break;
            }
            return;
        }
        Object objA = a(view);
        boolean z2 = false;
        switch (b2) {
            case 0:
                Boolean bool = (Boolean) objA;
                Boolean bool2 = (Boolean) obj;
                if ((bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue())) {
                    z2 = true;
                }
                z = !z2;
                break;
            case 1:
                zEquals = TextUtils.equals((CharSequence) objA, (CharSequence) obj);
                z = !zEquals;
                break;
            case 2:
                zEquals = TextUtils.equals((CharSequence) objA, (CharSequence) obj);
                z = !zEquals;
                break;
            default:
                Boolean bool3 = (Boolean) objA;
                Boolean bool4 = (Boolean) obj;
                if ((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue())) {
                    z2 = true;
                }
                z = !z2;
                break;
        }
        if (z) {
            View.AccessibilityDelegate accessibilityDelegateC = dzi.c(view);
            if (accessibilityDelegateC == null) {
                n4Var = null;
            } else {
                n4Var = accessibilityDelegateC instanceof m4 ? ((m4) accessibilityDelegateC).a : new n4(accessibilityDelegateC);
            }
            if (n4Var == null) {
                n4Var = new n4();
            }
            dzi.h(view, n4Var);
            view.setTag(this.a, obj);
            dzi.e(view, this.d);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public syi(int i, Class cls, int i2, int i3) {
        this.a = i;
        this.b = cls;
        this.d = i2;
        this.c = i3;
    }
}
