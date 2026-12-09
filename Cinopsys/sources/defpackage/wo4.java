package defpackage;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class wo4 extends hz1 {
    public final TextView e;
    public final ro4 f;
    public boolean g = true;

    public wo4(TextView textView) {
        this.e = textView;
        this.f = new ro4(textView);
    }

    public final void T0() {
        TextView textView = this.e;
        TransformationMethod transformationMethod = textView.getTransformationMethod();
        if (this.g) {
            if (!(transformationMethod instanceof ap4) && !(transformationMethod instanceof PasswordTransformationMethod)) {
                transformationMethod = new ap4(transformationMethod);
            }
        } else if (transformationMethod instanceof ap4) {
            transformationMethod = ((ap4) transformationMethod).q;
        }
        textView.setTransformationMethod(transformationMethod);
    }

    @Override // defpackage.hz1
    public final InputFilter[] f0(InputFilter[] inputFilterArr) {
        if (!this.g) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof ro4) {
                    sparseArray.put(i, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (sparseArray.indexOfKey(i3) < 0) {
                    inputFilterArr2[i2] = inputFilterArr[i3];
                    i2++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i4 = 0;
        while (true) {
            ro4 ro4Var = this.f;
            if (i4 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = ro4Var;
                return inputFilterArr3;
            }
            if (inputFilterArr[i4] == ro4Var) {
                return inputFilterArr;
            }
            i4++;
        }
    }

    @Override // defpackage.hz1
    public final void v0(boolean z) {
        if (z) {
            T0();
        }
    }

    @Override // defpackage.hz1
    public final void w0(boolean z) {
        this.g = z;
        T0();
        TextView textView = this.e;
        textView.setFilters(f0(textView.getFilters()));
    }
}
