package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class iv {
    public int a;
    public Object b;
    public Object c;

    public iv(byte b) {
        switch (b) {
            case 5:
                this.b = new z30(16);
                this.c = new LinkedHashMap();
                break;
            default:
                this.b = new int[16];
                this.c = new je0();
                break;
        }
    }

    public static int n(int i, List list) {
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            int i4 = ((to7) list.get(i3)).a - i;
            if (i4 < 0) {
                i2 = i3 + 1;
            } else {
                if (i4 <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public final void a() {
        ImageView imageView = (ImageView) this.b;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            zh4.a(drawable);
            xbh xbhVar = (xbh) this.c;
            if (xbhVar != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = w70.b;
                hbd.i(drawable, xbhVar, drawableState);
            }
        }
    }

    public final boolean b(int i, int i2) {
        int i3 = i(i);
        return i3 == i2 || i3 == -1 || i3 == -2;
    }

    public final void c(int i, int i2) {
        if (i > 131072) {
            m17.a("Requested item capacity " + i + " is larger than max supported: 131072!");
        }
        int[] iArr = (int[]) this.b;
        if (iArr.length < i) {
            int length = iArr.length;
            while (length < i) {
                length <<= 1;
            }
            int[] iArr2 = new int[length];
            ze0.C0(i2, 0, 12, (int[]) this.b, iArr2);
            this.b = iArr2;
        }
    }

    public final void d(int i) {
        je0 je0Var = (je0) this.c;
        int i2 = this.a;
        int i3 = i - i2;
        if (i3 < 0 || i3 >= 131072) {
            int iMax = Math.max(i - (((int[]) this.b).length / 2), 0);
            this.a = iMax;
            int i4 = iMax - i2;
            int[] iArr = (int[]) this.b;
            if (i4 >= 0) {
                if (i4 < iArr.length) {
                    ze0.y0(0, i4, iArr.length, iArr, iArr);
                }
                int[] iArr2 = (int[]) this.b;
                Arrays.fill(iArr2, Math.max(0, iArr2.length - i4), ((int[]) this.b).length, 0);
            } else {
                int i5 = -i4;
                if (iArr.length + i5 < 131072) {
                    c(iArr.length + i5 + 1, i5);
                } else {
                    if (i5 < iArr.length) {
                        ze0.y0(i5, 0, iArr.length - i5, iArr, iArr);
                    }
                    int[] iArr3 = (int[]) this.b;
                    Arrays.fill(iArr3, 0, Math.min(iArr3.length, i5), 0);
                }
            }
        } else {
            c(i3 + 1, 0);
        }
        while (!je0Var.isEmpty() && ((to7) je0Var.first()).a < this.a) {
            je0Var.removeFirst();
        }
        while (!je0Var.isEmpty() && ((to7) je0Var.last()).a > this.a + ((int[]) this.b).length) {
            je0Var.removeLast();
        }
    }

    public final int e(int i, int i2) {
        int length = this.a + ((int[]) this.b).length;
        for (int i3 = i + 1; i3 < length; i3++) {
            if (b(i3, i2)) {
                return i3;
            }
        }
        return this.a + ((int[]) this.b).length;
    }

    public final int f(int i, int i2) {
        do {
            i--;
            if (-1 >= i) {
                return -1;
            }
        } while (!b(i, i2));
        return i;
    }

    public final List g() {
        return (ArrayList) this.b;
    }

    public final int[] h(int i) {
        je0 je0Var = (je0) this.c;
        to7 to7Var = (to7) ql2.N0(n(i, je0Var), je0Var);
        if (to7Var != null) {
            return to7Var.b;
        }
        return null;
    }

    public final int i(int i) {
        int i2 = this.a;
        if (i < i2) {
            return -1;
        }
        int[] iArr = (int[]) this.b;
        if (i < iArr.length + i2) {
            return iArr[i - i2] - 1;
        }
        return -1;
    }

    public final int j() {
        return this.a;
    }

    public final void k(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.b;
        Context context = imageView.getContext();
        int[] iArr = ppc.f;
        fsc fscVarN = fsc.n(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) fscVarN.u;
        dzi.g(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) fscVarN.u, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = rpe.O(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                zh4.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(fscVarN.f(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(zh4.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            fscVarN.p();
        }
    }

    public final int l(dfd dfdVar) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.c;
        int i = this.a;
        this.a = i + 1;
        String strValueOf = String.valueOf(i);
        strValueOf.getClass();
        String strConcat = dfdVar.a;
        if (strConcat == null) {
            linkedHashMap.put(strValueOf, dfdVar);
            strConcat = "format:".concat(strValueOf);
        }
        return ((z30) this.b).h(dfd.b, strConcat);
    }

    public final void m() {
        ze0.I0(0, 0, 6, (int[]) this.b);
        ((je0) this.c).clear();
    }

    public final void o(int[] iArr, int i) {
        je0 je0Var = (je0) this.c;
        int iN = n(i, je0Var);
        if (iN < 0) {
            if (iArr == null) {
                return;
            }
            je0Var.add(-(iN + 1), new to7(iArr, i));
        } else if (iArr == null) {
            je0Var.d(iN);
        } else {
            ((to7) je0Var.get(iN)).b = iArr;
        }
    }

    public final void p(int i, int i2) {
        if (i < 0) {
            m17.a("Negative lanes are not supported");
        }
        d(i);
        ((int[]) this.b)[i - this.a] = i2 + 1;
    }

    public final String q() {
        hz3 hz3Var = (hz3) this.b;
        String strB = hz3Var.b("X-GUploader-UploadID");
        return tb2.l("HttpResponse:\n   ", this.a, "  ", String.valueOf(hz3Var), strB == null ? "\n No upload id." : "\n Upload id: ".concat(strB));
    }

    public iv(ArrayList arrayList, int i, MotionEvent motionEvent) {
        this.b = arrayList;
        this.a = i;
        this.c = motionEvent;
        if (arrayList.isEmpty()) {
            ds.i("changes cannot be empty");
            throw null;
        }
    }

    public iv(ImageView imageView) {
        this.a = 0;
        this.b = imageView;
    }
}
