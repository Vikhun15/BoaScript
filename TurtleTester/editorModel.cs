using System;
using System.Collections.Generic;
using System.IO;
using System.Linq;
using System.Security.Policy;
using System.Text;
using System.Threading.Tasks;
using ICSharpCode.AvalonEdit;
using ICSharpCode.AvalonEdit.Highlighting;

namespace TurtleTester
{
    class editorModel
    {
        public string filename { get; set; }
        public string language { get; set; }
        public TextEditor editor { get; set; }

        public editorModel(string filename, string path)
        {
            string text = File.ReadAllText(Path.Combine(path, filename));
            this.filename = filename;

            editor = new TextEditor();

            if (filename.Split('.')[1].ToLower() == "boa")
            {
                editor.SyntaxHighlighting = ICSharpCode.AvalonEdit.Highlighting.HighlightingManager.Instance.GetDefinition("Boascript");
                this.language = "Boascript";
            }
            else
            {
                editor.SyntaxHighlighting = ICSharpCode.AvalonEdit.Highlighting.HighlightingManager.Instance.GetDefinition("Text");
                this.language = "Other";
            }

            editor.Text = text;
        }
    }
}
