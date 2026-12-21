package com.mymedical.phonediary.util;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* compiled from: SearchQuery.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/mymedical/phonediary/util/SearchQuery;", "", "<init>", "()V", "NUMBER_LIKE", "Lkotlin/text/Regex;", "parse", "Lcom/mymedical/phonediary/util/SearchQuery$Parsed;", "raw", "", "Parsed", "app_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class SearchQuery {
    public static final SearchQuery INSTANCE = new SearchQuery();
    private static final Regex NUMBER_LIKE = new Regex("^[0-9+()\\-\\s]+$");

    private SearchQuery() {
    }

    /* compiled from: SearchQuery.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/mymedical/phonediary/util/SearchQuery$Parsed;", "", "namePattern", "", "digits", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getNamePattern", "()Ljava/lang/String;", "getDigits", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Parsed {
        private final String digits;
        private final String namePattern;

        public static /* synthetic */ Parsed copy$default(Parsed parsed, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = parsed.namePattern;
            }
            if ((i & 2) != 0) {
                str2 = parsed.digits;
            }
            return parsed.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getNamePattern() {
            return this.namePattern;
        }

        /* renamed from: component2, reason: from getter */
        public final String getDigits() {
            return this.digits;
        }

        public final Parsed copy(String namePattern, String digits) {
            Intrinsics.checkNotNullParameter(namePattern, "namePattern");
            Intrinsics.checkNotNullParameter(digits, "digits");
            return new Parsed(namePattern, digits);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Parsed)) {
                return false;
            }
            Parsed parsed = (Parsed) other;
            return Intrinsics.areEqual(this.namePattern, parsed.namePattern) && Intrinsics.areEqual(this.digits, parsed.digits);
        }

        public int hashCode() {
            return (this.namePattern.hashCode() * 31) + this.digits.hashCode();
        }

        public String toString() {
            return "Parsed(namePattern=" + this.namePattern + ", digits=" + this.digits + ")";
        }

        public Parsed(String namePattern, String digits) {
            Intrinsics.checkNotNullParameter(namePattern, "namePattern");
            Intrinsics.checkNotNullParameter(digits, "digits");
            this.namePattern = namePattern;
            this.digits = digits;
        }

        public final String getDigits() {
            return this.digits;
        }

        public final String getNamePattern() {
            return this.namePattern;
        }
    }

    public final Parsed parse(String raw) {
        String text = StringsKt.trim((CharSequence) (raw == null ? "" : raw)).toString();
        String escaped = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(text, "\\", "\\\\", false, 4, (Object) null), "%", "\\%", false, 4, (Object) null), "_", "\\_", false, 4, (Object) null);
        String digits = "";
        if ((text.length() > 0) && NUMBER_LIKE.matches(text)) {
            String str = text;
            Appendable sb = new StringBuilder();
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if ((('0' > charAt || charAt >= ':') ? (char) 0 : (char) 1) != 0) {
                    sb.append(charAt);
                }
            }
            String sb2 = ((StringBuilder) sb).toString();
            if (sb2.length() > 2 && StringsKt.startsWith$default(sb2, "00", false, 2, (Object) null)) {
                digits = sb2.substring(2);
                Intrinsics.checkNotNullExpressionValue(digits, "substring(...)");
            } else if (sb2.length() <= 1 || !StringsKt.startsWith$default(sb2, "0", false, 2, (Object) null)) {
                digits = sb2;
            } else {
                digits = sb2.substring(1);
                Intrinsics.checkNotNullExpressionValue(digits, "substring(...)");
            }
        }
        return new Parsed("%" + escaped + "%", digits);
    }
}
