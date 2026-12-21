package com.mymedical.phonediary.util;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: PhoneNumberNormalizer.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/mymedical/phonediary/util/PhoneNumberNormalizer;", "", "<init>", "()V", "DEFAULT_COUNTRY_CODE", "", "MIN_DIGITS", "", "MAX_DIGITS", "normalize", "raw", "app_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class PhoneNumberNormalizer {
    private static final String DEFAULT_COUNTRY_CODE = "91";
    public static final PhoneNumberNormalizer INSTANCE = new PhoneNumberNormalizer();
    private static final int MAX_DIGITS = 15;
    private static final int MIN_DIGITS = 7;

    private PhoneNumberNormalizer() {
    }

    public final String normalize(String raw) {
        String e164;
        String str = null;
        if (raw == null) {
            return null;
        }
        String text = StringsKt.trim((CharSequence) StringsKt.substringBefore$default(StringsKt.substringBefore$default(raw, ';', (String) null, 2, (Object) null), ',', (String) null, 2, (Object) null)).toString();
        boolean z = false;
        if (!(text.length() == 0) && !StringsKt.startsWith$default(text, "-", false, 2, (Object) null)) {
            boolean hasPlus = StringsKt.startsWith$default(text, "+", false, 2, (Object) null);
            String str2 = text;
            Appendable sb = new StringBuilder();
            int i = 0;
            int length = str2.length();
            while (i < length) {
                char charAt = str2.charAt(i);
                String str3 = str;
                if ((('0' > charAt || charAt >= ':') ? (char) 0 : (char) 1) != 0) {
                    sb.append(charAt);
                }
                i++;
                str = str3;
            }
            String str4 = str;
            String digits = ((StringBuilder) sb).toString();
            if (digits.length() == 0) {
                return str4;
            }
            if (hasPlus) {
                e164 = "+" + digits;
            } else if (StringsKt.startsWith$default(digits, "00", false, 2, (Object) str4)) {
                String substring = digits.substring(2);
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                e164 = "+" + substring;
            } else if (digits.length() == 10 && !StringsKt.startsWith$default(digits, "0", false, 2, (Object) null)) {
                e164 = "+91" + digits;
            } else if (digits.length() == 11 && StringsKt.startsWith$default(digits, "0", false, 2, (Object) null)) {
                String substring2 = digits.substring(1);
                Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                e164 = "+91" + substring2;
            } else {
                int length2 = digits.length();
                if (11 <= length2 && length2 < 16) {
                    e164 = "+" + digits;
                } else {
                    return null;
                }
            }
            int count = e164.length() - 1;
            if (7 <= count && count < 16) {
                z = true;
            }
            if (!z || e164.charAt(1) == '0') {
                return null;
            }
            return e164;
        }
        return null;
    }
}
