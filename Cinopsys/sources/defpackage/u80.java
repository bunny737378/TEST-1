package defpackage;

import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.text.BreakIterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class u80 {
    public final /* synthetic */ byte a = 1;
    public int b;
    public int c;
    public Object d;
    public Object e;

    public u80(CharSequence charSequence, int i, Locale locale) {
        this.d = charSequence;
        if (charSequence.length() < 0) {
            k17.a("input start index is outside the CharSequence");
        }
        if (i < 0 || i > charSequence.length()) {
            k17.a("input end index is outside the CharSequence");
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.e = wordInstance;
        this.b = 0;
        this.c = Math.min(charSequence.length(), i + 50);
        wordInstance.setText(new d52(charSequence, i));
    }

    public static Handler d() {
        return new Handler(Looper.getMainLooper());
    }

    public final void a(final int i) {
        d().post(new Runnable() { // from class: lbd
            @Override // java.lang.Runnable
            public final void run() {
                this.q.l(i);
            }
        });
    }

    public final void b(Typeface typeface) {
        d().post(new yt(this, typeface, (byte) 10));
    }

    public final void c(int i) {
        int i2 = this.b;
        int i3 = this.c;
        boolean z = false;
        if (i <= i3 && i2 <= i) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sbS = cg5.s(i, i2, "Invalid offset: ", ". Valid range is [", " , ");
        sbS.append(i3);
        sbS.append("]");
        k17.a(sbS.toString());
    }

    public final int e() {
        ou5 ou5Var = (ou5) this.e;
        String str = (String) this.d;
        if (ou5Var == null) {
            return str.length();
        }
        return (ou5Var.b - ou5Var.a()) + (str.length() - (this.c - this.b));
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e  */
    public final boolean f(int i) {
        io4 io4VarA;
        CharSequence charSequence = (CharSequence) this.d;
        int i2 = this.b;
        int i3 = i2 + 1;
        int i4 = this.c;
        if (i > i4 || i3 > i) {
            return false;
        }
        if (!Character.isLetterOrDigit(Character.codePointBefore(charSequence, i))) {
            int i5 = i - 1;
            if (i5 >= i4 || i2 > i5) {
                return false;
            }
            if (io4.d()) {
                io4VarA = io4.a();
                if (io4VarA.c() != 1) {
                    io4VarA = null;
                }
            } else {
                io4VarA = null;
            }
            if (io4VarA == null || io4VarA.b(charSequence, i5) == -1) {
                return false;
            }
        }
        return true;
    }

    public final boolean g(int i) {
        int i2 = this.b + 1;
        if (i > this.c || i2 > i) {
            return false;
        }
        return xuh.u(Character.codePointBefore((CharSequence) this.d, i));
    }

    public final boolean h(int i) {
        int i2 = this.b;
        if (i >= this.c || i2 > i) {
            return false;
        }
        CharSequence charSequence = (CharSequence) this.d;
        if (Character.isLowSurrogate(charSequence.charAt(i)) && i > i2) {
            int i3 = i - 1;
            if (Character.isHighSurrogate(charSequence.charAt(i3))) {
                i = i3;
            }
        }
        return Character.isLetterOrDigit(Character.codePointAt(charSequence, i));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    public final boolean i(int i) {
        io4 io4VarA;
        int i2 = this.b;
        int i3 = this.c;
        if (i >= i3 || i2 > i) {
            return false;
        }
        if (!h(i)) {
            if (i >= i3 || i2 > i) {
                return false;
            }
            if (io4.d()) {
                io4VarA = io4.a();
                if (io4VarA.c() != 1) {
                    io4VarA = null;
                }
            } else {
                io4VarA = null;
            }
            if (io4VarA == null || io4VarA.b((CharSequence) this.d, i) == -1) {
                return false;
            }
        }
        return true;
    }

    public final boolean j(int i) {
        int i2 = this.b;
        if (i >= this.c || i2 > i) {
            return false;
        }
        return xuh.u(Character.codePointAt((CharSequence) this.d, i));
    }

    public final int k(int i) {
        c(i);
        int iFollowing = ((BreakIterator) this.e).following(i);
        return (iFollowing == -1 || !p(iFollowing)) ? iFollowing : k(iFollowing);
    }

    public final void m(Typeface typeface) {
        int i;
        if (Build.VERSION.SDK_INT >= 28 && (i = this.b) != -1) {
            typeface = l50.d(typeface, i, (this.c & 2) != 0);
        }
        z80 z80Var = (z80) this.e;
        WeakReference weakReference = (WeakReference) this.d;
        if (z80Var.n) {
            z80Var.l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                boolean zIsAttachedToWindow = textView.isAttachedToWindow();
                int i2 = z80Var.j;
                if (zIsAttachedToWindow) {
                    textView.post(new v80(textView, typeface, i2));
                } else {
                    z80.d(textView, typeface, i2);
                }
            }
        }
    }

    public final int n(int i) {
        c(i);
        int iPreceding = ((BreakIterator) this.e).preceding(i);
        return (iPreceding == -1 || !p(iPreceding)) ? iPreceding : n(iPreceding);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00fc  */
    public final void o(int i, int i2, String str) {
        if (i > i2) {
            k17.a("start index must be less than or equal to end index: " + i + " > " + i2);
        }
        if (i < 0) {
            k17.a("start must be non-negative, but was " + i);
        }
        ou5 ou5Var = (ou5) this.e;
        if (ou5Var == null) {
            int iMax = Math.max(255, str.length() + 128);
            char[] cArr = new char[iMax];
            int iMin = Math.min(i, 64);
            int iMin2 = Math.min(((String) this.d).length() - i2, 64);
            String str2 = (String) this.d;
            int i3 = i - iMin;
            str2.getClass();
            str2.getChars(i3, i, cArr, 0);
            String str3 = (String) this.d;
            int i4 = iMax - iMin2;
            int i5 = iMin2 + i2;
            str3.getClass();
            str3.getChars(i2, i5, cArr, i4);
            str.getChars(0, str.length(), cArr, iMin);
            int length = str.length() + iMin;
            ou5 ou5Var2 = new ou5((byte) 0);
            ou5Var2.b = iMax;
            ou5Var2.c = cArr;
            ou5Var2.d = length;
            ou5Var2.e = i4;
            this.e = ou5Var2;
            this.b = i3;
            this.c = i5;
            return;
        }
        int i6 = this.b;
        int i7 = i - i6;
        int i8 = i2 - i6;
        if (i7 < 0 || i8 > ou5Var.b - ou5Var.a()) {
            this.d = toString();
            this.e = null;
            this.b = -1;
            this.c = -1;
            o(i, i2, str);
            return;
        }
        int length2 = str.length() - (i8 - i7);
        if (length2 > ou5Var.a()) {
            int iA = length2 - ou5Var.a();
            int i9 = ou5Var.b;
            do {
                i9 <<= 1;
            } while (i9 - ou5Var.b < iA);
            char[] cArr2 = new char[i9];
            ze0.A0(ou5Var.c, cArr2, 0, 0, ou5Var.d);
            int i10 = ou5Var.b;
            int i11 = ou5Var.e;
            int i12 = i10 - i11;
            int i13 = i9 - i12;
            ze0.A0(ou5Var.c, cArr2, i13, i11, i12 + i11);
            ou5Var.c = cArr2;
            ou5Var.b = i9;
            ou5Var.e = i13;
        }
        int i14 = ou5Var.d;
        if (i7 >= i14) {
            int iA2 = ou5Var.a() + i7;
            int iA3 = ou5Var.a() + i8;
            int i15 = ou5Var.e;
            char[] cArr3 = ou5Var.c;
            ze0.A0(cArr3, cArr3, ou5Var.d, i15, iA2);
            i7 = ou5Var.d + (iA2 - i15);
            ou5Var.d = i7;
            ou5Var.e = iA3;
        } else if (i8 <= i14) {
            int i16 = i14 - i8;
            char[] cArr4 = ou5Var.c;
            ze0.A0(cArr4, cArr4, ou5Var.e - i16, i8, i14);
            ou5Var.d = i7;
            ou5Var.e -= i16;
        } else if (i8 >= i14) {
            ou5Var.e = ou5Var.a() + i8;
            ou5Var.d = i7;
        } else {
            int iA4 = ou5Var.a() + i7;
            int iA5 = ou5Var.a() + i8;
            int i17 = ou5Var.e;
            char[] cArr5 = ou5Var.c;
            ze0.A0(cArr5, cArr5, ou5Var.d, i17, iA4);
            i7 = ou5Var.d + (iA4 - i17);
            ou5Var.d = i7;
            ou5Var.e = iA5;
        }
        str.getChars(0, str.length(), ou5Var.c, i7);
        ou5Var.d = str.length() + ou5Var.d;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0042  */
    /* JADX WARN: Code duplicated, block: B:30:0x004d  */
    public final boolean p(int i) {
        io4 io4VarA;
        boolean z;
        boolean z2;
        CharSequence charSequence = (CharSequence) this.d;
        if (i > this.b && i < this.c) {
            if (io4.d()) {
                io4VarA = io4.a();
                if (io4VarA.c() != 1) {
                    io4VarA = null;
                }
            } else {
                io4VarA = null;
            }
            if (io4VarA != null) {
                int i2 = i - 1;
                boolean z3 = io4VarA.b(charSequence, i2) != -1;
                boolean z4 = io4VarA.b(charSequence, i) != -1;
                if (z3) {
                    z = true;
                    if (!z4 || h(i)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z && z2) {
                        return true;
                    }
                } else if (z4) {
                    if (h(i2)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z4) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (!z) {
                    }
                }
            }
        }
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                ou5 ou5Var = (ou5) this.e;
                String str = (String) this.d;
                if (ou5Var == null) {
                    return str;
                }
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) str, 0, this.b);
                sb.append(ou5Var.c, 0, ou5Var.d);
                char[] cArr = ou5Var.c;
                int i = ou5Var.e;
                sb.append(cArr, i, ou5Var.b - i);
                String str2 = (String) this.d;
                sb.append((CharSequence) str2, this.c, str2.length());
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public final void l(int i) {
    }

    public /* synthetic */ u80() {
    }

    public u80(z80 z80Var, int i, int i2, WeakReference weakReference) {
        this.e = z80Var;
        this.b = i;
        this.c = i2;
        this.d = weakReference;
    }
}
