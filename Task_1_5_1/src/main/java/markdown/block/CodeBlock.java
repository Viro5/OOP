package markdown.block;

import java.util.Objects;
import markdown.Element;



/**
 * Многострочный блок кода Markdown.
 */
public class CodeBlock extends Element {
    private final String code;
    private final String language;

    private CodeBlock(Builder builder) {
        this.code = builder.code;
        this.language = builder.language;
    }

    @Override
    public String toMarkdown() {
        return "```" + language + "\n" + code + "\n```";
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        CodeBlock that = (CodeBlock) other;
        return code.equals(that.code) && language.equals(that.language);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, language);
    }

    /** Builder блока кода. */
    public static class Builder {
        private String code = "";
        private String language = "";

        /** Задаёт содержимое блока. */
        public Builder withCode(String code) {
            this.code = Objects.requireNonNull(code, "code");
            return this;
        }

        /** Задаёт необязательное имя языка. */
        public Builder withLanguage(String language) {
            Objects.requireNonNull(language, "language");

            if (language.contains("`")
                    || language.contains("\n")
                    || language.contains("\r")) {
                throw new IllegalArgumentException("Invalid language");
            }

            this.language = language;
            return this;
        }

        /** Создаёт блок кода. */
        public CodeBlock build() {
            return new CodeBlock(this);
        }
    }
}